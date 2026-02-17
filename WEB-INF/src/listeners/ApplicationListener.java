package listeners;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.util.HashMap;
import java.util.Map;

@WebListener
public class ApplicationListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent servletContextEvent) {
        ServletContext servletContext = servletContextEvent.getServletContext();

        // Sample list of course topics (Ideally, fetch from the database)
        Map<Integer, String> courseTopics = new HashMap<>();
        courseTopics.put(1, "Java Programming");
        courseTopics.put(2, "Web Development");
        courseTopics.put(3, "Data Science");
        courseTopics.put(4, "Cyber Security");
        courseTopics.put(5, "Machine Learning");

        // Setting courseTopics as an application-wide attribute
        servletContext.setAttribute("courseTopics", courseTopics);

    }

    @Override
    public void contextDestroyed(ServletContextEvent servletContextEvent) {
        // Cleanup logic if needed
    }
}
