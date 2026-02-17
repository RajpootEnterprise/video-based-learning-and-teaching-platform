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
import models.UserType;

@WebServlet("/mentor_registration.do")
public class MentorSignupServlet extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        if (user != null) {
            int userType = user.getUserType().getUserTypeId();
            if (userType == 1) {
                request.getRequestDispatcher("WEB-INF/views/jsp/auth/mentor_signup.jsp").forward(request, response);
            } else if (userType == 2) {
                // request.getRequestDispatcher("WEB-INF/views/jsp/mentor/mentor_dashboard.jsp").forward(request, response);
                response.sendRedirect("mentor_dashboard.do");
            }
        } else {
            response.sendRedirect("signup.do");
        }
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        // 1️⃣ Check if user is logged in
        if (user == null) {
            response.sendRedirect("login.do");
            return;
        }

        // 2️⃣ Get parameters safely
        String expertise = request.getParameter("expertise");
        String experienceStr = request.getParameter("experience");

        // 3️⃣ Validate experience input before parsing
        int experience = 0;
        try {
            experience = Integer.parseInt(experienceStr);
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Experience must be a valid number.");
            request.getRequestDispatcher("WEB-INF/views/jsp/auth/mentor_signup.jsp").forward(request, response);
            return;
        }

        // 4️⃣ Check if required fields are missing or invalid
        if (expertise == null || expertise.trim().isEmpty() || experience <= 0) {
            request.setAttribute("error", "All fields are required, and experience must be greater than 0.");
            request.getRequestDispatcher("WEB-INF/views/jsp/auth/mentor_signup.jsp").forward(request, response);
            return;
        }

        // 5️⃣ Check user type
        int userType = user.getUserType().getUserTypeId();

        if (userType == 2) {
            response.sendRedirect("mentor_dashboard.do");
            return;
        }

        // 6️⃣ Convert learner to mentor
        if (userType == 1) {
            user.setUserType(new UserType(2, "mentor")); // Update user type
            if (user.updateUserType()) {
                System.out.println("true");
            }
        }

        // 7️⃣ Register trainer
        Trainer trainer = new Trainer(String.valueOf(experience), expertise);
        trainer.setUser(user);

        boolean isRegistered = trainer.signupTrainer();

        if (isRegistered) {
            session.setAttribute("user", user);
            session.setAttribute("trainer", trainer);
            response.sendRedirect("mentor_dashboard.do");
        } else {
            request.setAttribute("error", "Signup failed. Try again.");
            request.getRequestDispatcher("WEB-INF/views/jsp/auth/mentor_signup.jsp").forward(request, response);
        }
    }
}