
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet(value="/lifecycle", loadOnStartup=1)
public class ServletLifeCycle extends HttpServlet {

    int count = 0;

    public void init() throws ServletException {
        System.out.println("Servlet is initialized");
    }

    public void service(HttpServletRequest request,
                        HttpServletResponse response)
                        throws ServletException, IOException {

        count++;

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h1>Servlet Life Cycle</h1>");
        out.println("<h2>Servlet is servicing the request</h2>");
        out.println("<h3>Request Count: " + count + "</h3>");
        out.println("</body></html>");
    }

    public void destroy() {
        System.out.println("Servlet is destroyed");
    }
}
