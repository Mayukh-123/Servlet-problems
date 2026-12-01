import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/context")
public class ContextServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
                         throws ServletException, IOException {

        ServletContext ctx = getServletContext();

        String app = ctx.getInitParameter("appName");

        resp.setContentType("text/html");

        PrintWriter out = resp.getWriter();

        out.println("<html><body>");
        out.println("<h2>Application: " + app + "</h2>");
        out.println("<p>Server: " + ctx.getServerInfo() + "</p>");
        out.println("<p>Real path: " + ctx.getRealPath("/") + "</p>");
        out.println("</body></html>");

        ctx.log("ContextServlet was called");
    }
}
