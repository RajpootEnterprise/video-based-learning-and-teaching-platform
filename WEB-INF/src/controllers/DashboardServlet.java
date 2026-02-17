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
import models.Trainer;
import models.User;

@WebServlet({ "/learner_dashboard.do", "/mentor_dashboard.do" })
public class DashboardServlet extends HttpServlet {

    private static final int MENTOR_USER_TYPE_ID = 2; // Constant for better readability

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null || user.getUserType() == null) {
            response.sendRedirect("login.do");
            return;
        }

        String servletPath = request.getServletPath();

        switch (servletPath) {
            case "/learner_dashboard.do":
                forwardToPage(request, response, "WEB-INF/views/jsp/learner/learner_dashboard.jsp");
                break;

            case "/mentor_dashboard.do":
                handleMentorDashboard(request, response, session, user);
                break;

            default:
                response.sendRedirect("login.do");
        }
    }

    private void handleMentorDashboard(HttpServletRequest request, HttpServletResponse response, HttpSession session, User user)
            throws ServletException, IOException {
        if (user.getUserType().getUserTypeId() != MENTOR_USER_TYPE_ID) {
            response.sendRedirect("mentor_registration.do");
            return;
        }

        Trainer trainer = (Trainer) session.getAttribute("trainer");

        if (trainer != null) {
            ArrayList<Course> trainerCourses = new Course(trainer).collectAllCourses();
            session.setAttribute("trainer_courses", trainerCourses);
            forwardToPage(request, response, "WEB-INF/views/jsp/mentor/mentor_dashboard.jsp");
        } else {
            forwardToPage(request, response, "WEB-INF/views/jsp/auth/mentor_signup.jsp");
        }
    }

    private void forwardToPage(HttpServletRequest request, HttpServletResponse response, String page)
            throws ServletException, IOException {
        request.getRequestDispatcher(page).forward(request, response);
    }
}
