import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class AuthFilter implements Filter {
    public void doFilter(ServletRequest req, ServletResponse resp,
                         FilterChain chain) throws IOException, ServletException {
        HttpServletRequest r=(HttpServletRequest)req;
        HttpServletResponse response=(HttpServletResponse)resp;
        String p=r.getRequestURI().substring(r.getContextPath().length());

        if(p.equals("/login")) {
            chain.doFilter(req,resp);
            return;
        }

        HttpSession s=r.getSession(false);
        if(s!=null && s.getAttribute("user")!=null)
            chain.doFilter(req,resp);
        else
            response.sendRedirect(r.getContextPath()+"/login");
    }
}
