package filters;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.annotation.WebFilter;

@WebFilter({"/course_edit.do", "/course_delete.do", "/course_add.do", "/course_copy.do", "/course_chart.do", "/course_download.do"})
public class TrainerCheckFilter implements Filter{
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpSession session = ((HttpServletRequest) request).getSession(false);
        if (session != null && session.getAttribute("trainer") != null) {
            // Allow the request to proceed
            chain.doFilter(request, response);
        } else {
            // Redirect to an error page or send an error response
            ((HttpServletResponse)response).sendRedirect("/mentor_registration.do");
            chain.doFilter(request, response);
        }
    }
    
}
