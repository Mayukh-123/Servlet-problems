import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

public class LogoutServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req,HttpServletResponse resp)
            throws IOException {
        HttpSession s=req.getSession(false);
        if(s!=null) s.invalidate();
        resp.sendRedirect(resp.encodeRedirectURL("login"));
    }
}
