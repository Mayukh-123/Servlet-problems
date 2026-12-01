import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/rewrite")
public class URLRewriteServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
                         throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String url = resp.encodeURL("cart");

        out.println("<html><body>");
        out.println("<h2>URL Rewriting Example</h2>");
        out.println("<a href='" + url + "'>View Cart</a>");
        out.println("</body></html>");

        resp.encodeRedirectURL("home");
    }
}
