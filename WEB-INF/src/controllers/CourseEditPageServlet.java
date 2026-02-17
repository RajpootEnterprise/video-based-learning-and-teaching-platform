package controllers;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import java.io.IOException;

@WebServlet("/course_edit_page.do")
public class CourseEditPageServlet extends HttpServlet {
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Set response type
        response.setContentType("text/html");
        response.setCharacterEncoding("UTF-8");

        // Check if the user is logged in
        if (request.getSession().getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login.do");
            return;
        }
        if (request.getSession().getAttribute("trainer") == null) {
            response.sendRedirect(request.getContextPath() + "/mentor_registration.do");
            return;
            
        }

        // Forward to the course edit page
        request.getRequestDispatcher("WEB-INF/views/jsp/mentor/course_edit.jsp").forward(request, response);
    }
    
}
