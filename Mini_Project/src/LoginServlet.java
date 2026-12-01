import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

public class LoginServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req,HttpServletResponse resp)
            throws IOException {
        resp.setContentType("text/html");
        String saved="";
        Cookie[] cs=req.getCookies();
        if(cs!=null) for(Cookie c:cs)
            if(c.getName().equals("savedUser")) saved=c.getValue();

        PrintWriter out=resp.getWriter();
        out.println("<html><body style='font-family:Arial;text-align:center;margin-top:70px'>");
        out.println("<h1>Online Book Store</h1><h2>Login</h2>");
        out.println("<form method='post' action='"+resp.encodeURL("login")+"'>");
        out.println("Username: <input name='username' value='"+saved+"' required><br><br>");
        out.println("Password: <input type='password' name='password' required><br><br>");
        out.println("<input type='checkbox' name='remember'> Remember my username<br><br>");
        out.println("<button>Login</button></form>");
        out.println("<p>Demo: student / java123</p>");
        out.println("</body></html>");
    }

    protected void doPost(HttpServletRequest req,HttpServletResponse resp)
            throws IOException {
        String user=req.getParameter("username");
        String pass=req.getParameter("password");

        if("student".equals(user) && "java123".equals(pass)) {
            HttpSession s=req.getSession();
            s.setAttribute("user",user);
            s.setAttribute("cart",new java.util.LinkedHashMap<Integer,Integer>());
            s.setMaxInactiveInterval(900);

            boolean remember=req.getParameter("remember")!=null;
            Cookie c=new Cookie("savedUser",remember?user:"");
            c.setMaxAge(remember?604800:0);
            c.setPath(req.getContextPath());
            resp.addCookie(c);
            resp.sendRedirect(resp.encodeRedirectURL("home"));
        } else {
            resp.sendRedirect("login?error=1");
        }
    }
}
