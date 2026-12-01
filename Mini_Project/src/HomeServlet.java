import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.concurrent.atomic.AtomicInteger;

public class HomeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req,HttpServletResponse resp)
            throws ServletException,IOException {
        resp.setContentType("text/html");
        AtomicInteger visits=(AtomicInteger)getServletContext().getAttribute("visits");
        int count=visits.incrementAndGet();
        PrintWriter out=resp.getWriter();
        req.getRequestDispatcher("/header").include(req,resp);
        out.println("<h2>Welcome to our Online Book Store!</h2>");
        out.println("<p>Visit count: "+count+"</p>");
        out.println("<p>Active users: "+getServletContext().getAttribute("activeUsers")+"</p>");
        out.println("<p>Browse our books and add your favourites to the cart.</p>");
    }
}
