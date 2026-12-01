import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.annotation.WebInitParam;

@WebServlet(
    urlPatterns = "/greet",
    initParams = @WebInitParam(name = "greeting", value = "Welcome")
)
public class GreetServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
                         throws ServletException, IOException {

        String g = getServletConfig().getInitParameter("greeting");

        resp.setContentType("text/html");
        resp.getWriter().println(g + "!");
    }
}