import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
                         throws ServletException, IOException {

        HttpSession s = req.getSession(false);

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        if (s != null && s.getAttribute("user") != null) {

            String user = (String) s.getAttribute("user");

            out.println("<h2>Welcome " + user + "!</h2>");
            out.println("<a href='logout'>Logout</a>");

        } else {
            out.println("<h2>Please login first!</h2>");
            out.println("<a href='login.html'>Login</a>");
        }
    }
}