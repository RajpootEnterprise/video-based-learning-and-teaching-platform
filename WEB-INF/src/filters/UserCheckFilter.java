// package filters;

// import javax.servlet.Filter;
// import javax.servlet.FilterChain;
// import javax.servlet.ServletException;
// import javax.servlet.ServletRequest;
// import javax.servlet.ServletResponse;
// import javax.servlet.annotation.WebFilter;
// import javax.servlet.http.HttpServletRequest;
// import javax.servlet.http.HttpServletResponse;
// import javax.servlet.http.HttpSession;
// import java.io.IOException;

// @WebFilter("/*") // Apply to all URLs
// public class UserCheckFilter implements Filter {
//     public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
//         HttpServletRequest req = (HttpServletRequest) request;
//         HttpServletResponse res = (HttpServletResponse) response;
//         System.out.println("UserCheckFilter: Checking user session...");
//         // Check if the user is logged in
//         HttpSession session = req.getSession(false);
//         if (session == null || session.getAttribute("user") == null) {
//             // User is not logged in, redirect to login page
//             res.sendRedirect(req.getContextPath() + "/login.jsp");
//             return;
//         }
        
//         // User is logged in, continue with the request
//         chain.doFilter(request, response);
//     }
// }
