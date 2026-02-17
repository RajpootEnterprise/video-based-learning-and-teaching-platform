package controllers;

import java.io.File;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import models.User;
import models.UserType;
// import utils.Email;
import utils.RecaptchaVerifier;

@WebServlet("/signup.do")
public class SignupServlet extends HttpServlet {
    String recaptchaResponse = "";

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("WEB-INF/views/jsp/auth/signup.jsp").forward(request, response);
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        String recaptchaResponse = request.getParameter("g-recaptcha-response");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        // String requestSenderPage = request.getParameter("redirectTo");

        if (recaptchaResponse != null && name != null && email != null && password != null) {
            User user = new User(name, email, password);
            user.setUserType(new UserType(1));
            if (RecaptchaVerifier.verify(recaptchaResponse)) {
                if (user.signupUser()) {
                    String uploadPath = getServletContext().getRealPath("/WEB-INF/uploads/users");
                    File uploadDir = new File(uploadPath, user.getEmail());
                    if (!uploadDir.exists()) {
                        uploadDir.mkdir();
                    }

                    // Email mail = new Email(user);
                    // mail.createEmail();
                    // mail.send();

                    request.getSession().setAttribute("user", user);
                    // response.sendRedirect(requestSenderPage);
                    response.sendRedirect("home.do");
                }
            }
        }
        // else {
        //     // response.sendRedirect("signup.do");
        // }
    }
}