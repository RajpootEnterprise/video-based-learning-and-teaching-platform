package controllers;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;

import models.Course;

@WebServlet("/get_courses.do")
public class GetCourseServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Default offset to 0 if not provided or invalid
        Integer offset = 0;
        try {
            String offsetParam = request.getParameter("offset");
            if (offsetParam != null) {
                offset = Integer.parseInt(offsetParam);
            }
        } catch (NumberFormatException e) {
            offset = 0; // Default to 0 if offset is invalid
        }

        response.setContentType("application/json");
        PrintWriter out = response.getWriter();

        // Fetch courses from the database
        List<Course> courses = new Course().getAllCourses(offset);
        if (courses == null) {
            courses = new ArrayList<>(); // Return an empty list if no courses are found
        }

        // Convert the list of courses to JSON
        Gson gson = new Gson();
        String json = gson.toJson(courses);
        out.print(json);
        out.flush();
    }
}