package controllers;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import models.Trainer;
import models.User;
import utils.RecaptchaVerifier;

@WebServlet({"/login.do"})
public class LoginServlet extends HttpServlet{
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("WEB-INF/views/jsp/auth/login.jsp").forward(request, response);
    }
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String recaptchaResponse = request.getParameter("g-recaptcha-response");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        // String requestSenderPage = request.getParameter("redirectTo");

        if (recaptchaResponse != null && email != null && password != null) {
            User user = new User(email, password);
            if (RecaptchaVerifier.verify(recaptchaResponse)) {
                if (user.signinUser()) {
                    HttpSession session = request.getSession();
                    if (user.getUserType().getUserTypeId() == 2) {
                        Trainer trainer = new Trainer(user);
                        trainer.initialize();
                        session.setAttribute("trainer", trainer);
                    }
                    session.setAttribute("user", user);
                    // response.sendRedirect(requestSenderPage);
                    response.sendRedirect("home.do");
                } else {
                    request.setAttribute("error", "Invalid email or password");
                    request.getRequestDispatcher("WEB-INF/views/jsp/auth/login.jsp").forward(request, response);
                }
            }
        } else {
            response.sendRedirect("login.do");
        }
    }
}