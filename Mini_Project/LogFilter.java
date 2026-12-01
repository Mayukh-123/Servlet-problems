import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class LogFilter implements Filter {
    public void doFilter(ServletRequest req, ServletResponse resp,
                         FilterChain chain) throws IOException, ServletException {
        long start=System.currentTimeMillis();
        HttpServletRequest r=(HttpServletRequest)req;
        System.out.println("Request: "+r.getMethod()+" "+r.getRequestURI());
        chain.doFilter(req,resp);
        System.out.println("Time: "+(System.currentTimeMillis()-start)+" ms");
    }
}
