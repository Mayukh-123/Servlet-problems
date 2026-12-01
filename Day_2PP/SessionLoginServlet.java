import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/sessionlogin")
public class SessionLoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
                          throws ServletException, IOException {

        String username = req.getParameter("username");

        HttpSession session = req.getSession();
        session.setAttribute("user", username);
        session.setMaxInactiveInterval(15 * 60);

        resp.sendRedirect("profile");
    }
}