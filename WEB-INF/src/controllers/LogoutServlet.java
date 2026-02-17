package controllers;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/logout.do")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Invalidate session to log out user
        HttpSession session = request.getSession(false); // Avoid creating a new session if none exists
        if (session != null) {
            session.invalidate();
        }

        // Redirect to home or login page
        response.sendRedirect(request.getContextPath() + "/login.do");
    }
}
