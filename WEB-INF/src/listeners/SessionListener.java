// package listeners;

// import javax.servlet.annotation.WebListener;
// import javax.servlet.http.HttpSession;
// import javax.servlet.http.HttpSessionEvent;
// import javax.servlet.http.HttpSessionListener;

// @WebListener
// public class SessionListener implements HttpSessionListener {
//     @Override
//     public void sessionDestroyed(HttpSessionEvent httpSessionEvent) {
//         HttpSession session = httpSessionEvent.getSession();
//         try {
//             session.getServletContext().getRequestDispatcher("/login.do").forward(null, null);
//         } catch (Exception e) {
//             e.printStackTrace();
//         }

//     }
// }