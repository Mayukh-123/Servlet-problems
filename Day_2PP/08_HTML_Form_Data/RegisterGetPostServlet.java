import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/register")
public class RegisterGetPostServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
                         throws ServletException, IOException {

        resp.sendRedirect("register.html");
    }

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
                          throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String name = req.getParameter("name");
        String gender = req.getParameter("gender");
        String city = req.getParameter("city");
        String[] skills = req.getParameterValues("skill");

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        out.println("<h2>Registration Details</h2>");
        out.println("<p>Name: " + name + "</p>");
        out.println("<p>Gender: " + gender + "</p>");
        out.println("<p>City: " + city + "</p>");

        out.println("<p>Skills: " +
            (skills == null ? "none" : String.join(", ", skills))
            + "</p>");
    }
}