package controllers;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import models.Course;
import models.CourseTopic;
import models.SubTopic;
import models.Trainer;
import models.User;

@WebServlet("/course_details.do")
public class CourseDetailServlet extends HttpServlet {
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;

        // Redirect to login if user is not logged in
        if (user == null) {
            response.sendRedirect("login.do");
            return;
        }

        // Redirect to mentor registration if trainer is not found
        Trainer trainer = (Trainer) session.getAttribute("trainer");
        if (trainer == null) {
            response.sendRedirect("mentor_registration.do");
            return;
        }

        try {
            // Get courseId from request
            Integer courseId = Integer.parseInt(request.getParameter("courseId"));

            // Fetch course details
            Course course = Course.findById(trainer, courseId);
            if (course == null) {
                response.sendRedirect("error_page.do"); // Redirect to an error page if course is not found
                return;
            }

            // Fetch course topics (modules) and their subtopics (submodules)
            CourseTopic courseTopic = new CourseTopic(course);
            ArrayList<CourseTopic> courseTopics = courseTopic.getCourseTopics();

            for (CourseTopic ct : courseTopics) {
                SubTopic subTopic = new SubTopic(ct);
                ArrayList<SubTopic> subTopics = subTopic.getSubTopics();
                ct.setSubTopicsList(subTopics); // Set subtopics for each course topic
            }

            // Set attributes for the JSP
            course.setCourseTopicsList(courseTopics); // Attach topics to the course object
            request.setAttribute("course", course);

            // Forward to the JSP page
            request.getRequestDispatcher("WEB-INF/views/jsp/mentor/course_detail.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            response.sendRedirect("error_page.do"); // Redirect to an error page if courseId is invalid
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error_page.do"); // Redirect to a generic error page in case of exceptions
        }
    }
}