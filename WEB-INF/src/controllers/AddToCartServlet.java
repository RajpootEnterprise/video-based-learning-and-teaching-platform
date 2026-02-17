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

import models.Cart;
import models.CartItem;
import models.Course;
import models.User;

@WebServlet("/add_to_cart.do")
public class AddToCartServlet extends HttpServlet {

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        HttpSession session = request.getSession(false);

        if (session == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("{\"error\": \"User not logged in.\"}");
            return;
        }

        User user = (User)session.getAttribute("user");
        if (user == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("{\"error\": \"User not logged in.\"}");
            return;
        }

        try {
            Gson gson = new Gson();
            JsonObject jsonObject = gson.fromJson(request.getReader(), JsonObject.class);
            Integer courseId = Integer.parseInt(jsonObject.get("courseId").getAsString());
            System.out.println(courseId);
            
            // Fetch the course details (mocked or from a database)
            Course course = new Course(courseId);
            course = course.getCourseById();

            if (course == null) {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                response.getWriter().write("{\"error\": \"Course not found.\"}");
                return;
            }
            course.getStatus().getStatusById();

            // Get the user's session and cart
            Cart cart = (Cart) session.getAttribute("cart");

            if (cart == null) {
                cart = new Cart();
                session.setAttribute("cart", cart);
            }

            // Ensure the user is set in the cart
            cart.setUser(user);
            cart.setStatus(course.getStatus());

            // Add the course to the cart
            if (cart.addToCart(course)) {
                CartItem cartItem = new CartItem();
                cartItem.setCart(cart);
                cartItem.setCourse(course);
                if (!cartItem.exists()) {
                    if (cartItem.addToCartItems()) {
                        // Respond with success
                        response.setStatus(HttpServletResponse.SC_OK);
                        response.getWriter().write("{\"message\": \"Course added to cart successfully!\"}");
                    }
                }
            } else {
                // Respond with failure
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                response.getWriter().write("{\"error\": \"Failed to add course to cart.\"}");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\": \"An unexpected error occurred.\"}");
        }
    }
}