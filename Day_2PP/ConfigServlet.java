
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class ConfigServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
                         throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String appName = getServletContext()
                         .getInitParameter("appName");

        String greeting = getServletConfig()
                          .getInitParameter("greeting");

        out.println("<html><body>");
        out.println("<h1>Servlet Configuration</h1>");
        out.println("<h2>" + greeting + "!</h2>");
        out.println("<p>Application Name: " + appName + "</p>");
        out.println("<p>Servlet Name: " + getServletName() + "</p>");
        out.println("</body></html>");
    }
}
