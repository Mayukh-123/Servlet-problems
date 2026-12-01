import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.*;

public class CatalogServlet extends HttpServlet {
    private String currency;
    public void init() {
        currency=getServletConfig().getInitParameter("currency");
    }

    protected void doGet(HttpServletRequest req,HttpServletResponse resp)
            throws ServletException,IOException {
        resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
        req.getRequestDispatcher("/header").include(req,resp);
        out.println("<h2>Book Catalogue</h2><table border='1' cellpadding='10'>");
        out.println("<tr><th>ID</th><th>Title</th><th>Author</th><th>Price</th><th>Action</th></tr>");
        List<Book> books=(List<Book>)getServletContext().getAttribute("catalogue");
        for(Book b:books) {
            out.println("<tr><td>"+b.getId()+"</td><td>"+b.getTitle()+
                "</td><td>"+b.getAuthor()+"</td><td>"+currency+" "+b.getPrice()+"</td><td>");
            out.println("<form method='post' action='"+resp.encodeURL("cart")+"'>");
            out.println("<input type='hidden' name='id' value='"+b.getId()+"'>");
            out.println("<input type='hidden' name='action' value='add'>");
            out.println("<button>Add to Cart</button></form></td></tr>");
        }
        out.println("</table>");
    }
}
