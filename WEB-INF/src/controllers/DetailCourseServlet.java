package controllers;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import models.Course;

@WebServlet("/detail_course.do")
public class DetailCourseServlet extends HttpServlet {
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);

        // Check if the user is logged in
        if (session != null && session.getAttribute("user") != null) {
            // Parse JSON from request body
            Gson gson = new Gson();
            JsonObject jsonObject = gson.fromJson(request.getReader(), JsonObject.class);

            // Extract courseId from JSON
            if (jsonObject.has("courseId")) {
                int courseId = jsonObject.get("courseId").getAsInt();
                System.out.println("Received courseId: " + courseId); // Debugging log

                // Fetch course details
                Course course = new Course();
                course.setCourseId(courseId);
                course = course.getCourseById();

                // Check if course exists
                if (course != null && course.getCourseId() != null) {
                    if (course.getTrainer().getTrainerById() == null) {
                        System.out.println("fetching trainer failed");
                    }
                    
                    if (course.getStatus().getStatusById() == null) {
                        System.out.println("fetching status failed");
                    }
                    
                    System.out.println("Course found: " + course.getCourseName()); // Debugging log

                    // Convert course object to JSON

                    String courseJson = gson.toJson(course);
                    System.out.println("Course JSON: " + courseJson); // Debugging log

                    // Send JSON response
                    response.setContentType("application/json");
                    response.setStatus(HttpServletResponse.SC_OK);
                    response.getWriter().write(courseJson);

                } else {
                    System.out.println("Course not found for courseId: " + courseId); // Debugging log
                    response.setStatus(HttpServletResponse.SC_NOT_FOUND); // Send 404 status code
                    response.getWriter().write("{\"status\": \"error\", \"message\": \"Course not found\"}");
                }
            } else {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST); // Send 400 status code
                response.getWriter()
                        .write("{\"status\": \"error\", \"message\": \"Invalid request: courseId is missing\"}");
            }
        } else {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); // Send 401 status code
            response.getWriter().write("{\"status\": \"error\", \"message\": \"Unauthorized access\"}");
        }
    }
}