import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
                          throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String name = req.getParameter("name");
        String gender = req.getParameter("gender");
        String[] skills = req.getParameterValues("skill");
        String city = req.getParameter("city");

        out.println("<html><body>");
        out.println("<h2>Registration Details</h2>");
        out.println("Name: " + name + "<br>");
        out.println("Gender: " + gender + "<br>");
        out.println("Skills: ");

        if (skills != null) {
            for (String skill : skills) {
                out.println(skill + " ");
            }
        }

        out.println("<br>City: " + city);
        out.println("</body></html>");
    }
}