// package controllers;

// import java.io.IOException;
// import javax.servlet.ServletException;
// import javax.servlet.annotation.WebServlet;
// import javax.servlet.http.HttpServlet;
// import javax.servlet.http.HttpServletRequest;
// import javax.servlet.http.HttpServletResponse;

// import com.google.gson.Gson;
// import com.google.gson.stream.JsonReader;
// import models.Course;
// import models.Trainer;

// @WebServlet("/course_edit.do")
// public class CourseEditServlet extends HttpServlet {
//     public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
//     }
//     public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//         // Set response type
//         response.setContentType("application/json");
//         response.setCharacterEncoding("UTF-8");

//         Gson gson = new Gson();

//         // Use try-with-resources to automatically close JsonReader
//         try (JsonReader reader = new JsonReader(request.getReader())) {
//             Course course = gson.fromJson(reader, Course.class);

//             // Check if course object is null (invalid JSON)
//             if (course == null || course.getCourseId() == null || course.getCourseId() == 0) {
//                 response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
//                 response.getWriter().print("{\"success\": false, \"message\": \"Invalid or missing course_id\"}");
//                 return;
//             }

//             Course existingCourse = course.findById((Trainer)request.getSession().getAttribute("trainer"));
//             request.getSession().setAttribute("courseToEdit", existingCourse);
//             if (existingCourse == null) {
//                 response.setStatus(HttpServletResponse.SC_NOT_FOUND);
//                 response.getWriter().print("{\"success\": false, \"message\": \"Course not found\"}");
//                 return;
//             }

//             // Respond with success
//             response.getWriter().print("{\"success\": true, \"message\": \"Course ID processed successfully\"}");
//         } catch (Exception e) {
//             // Handle JSON parsing errors
//             response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
//             response.getWriter().print("{\"success\": false, \"message\": \"Invalid JSON format\"}");
//         }
//     }
// }
