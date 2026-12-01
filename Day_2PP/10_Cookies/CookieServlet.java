import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/cookie")
public class CookieServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
                         throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String action = req.getParameter("action");

        if ("delete".equals(action)) {
            Cookie del = new Cookie("username", "");
            del.setMaxAge(0);
            del.setPath("/");
            resp.addCookie(del);

            out.println("<h2>Cookie Deleted!</h2>");
            return;
        }

        Cookie[] cookies = req.getCookies();
        boolean found = false;

        if (cookies != null) {
            for (Cookie k : cookies) {
                if (k.getName().equals("username")) {
                    out.println("<h2>Welcome back " +
                                k.getValue() + "</h2>");
                    found = true;
                }
            }
        }

        if (!found) {
            Cookie c = new Cookie("username", "Mayukh");
            c.setMaxAge(7 * 24 * 60 * 60);
            c.setPath("/");
            c.setHttpOnly(true);
            resp.addCookie(c);

            out.println("<h2>Cookie Created!</h2>");
            out.println("<p>Refresh to read the cookie.</p>");
        }

        out.println("<a href='cookie?action=delete'>Delete Cookie</a>");
    }
}