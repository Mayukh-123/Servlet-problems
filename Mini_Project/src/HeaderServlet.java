import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

public class HeaderServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req,HttpServletResponse resp)
            throws IOException {
        String user=(String)req.getSession(false).getAttribute("user");
        PrintWriter out=resp.getWriter();
        out.println("<h1>Online Book Store</h1>");
        out.println("<p>Welcome, "+user+" | ");
        out.println("<a href='"+resp.encodeURL("home")+"'>Home</a> | ");
        out.println("<a href='"+resp.encodeURL("catalog")+"'>Catalogue</a> | ");
        out.println("<a href='"+resp.encodeURL("cart")+"'>Cart</a> | ");
        out.println("<a href='"+resp.encodeURL("logout")+"'>Logout</a></p><hr>");
    }
}
