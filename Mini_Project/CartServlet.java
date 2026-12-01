import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.*;

public class CartServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req,HttpServletResponse resp)
            throws ServletException,IOException {
        resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
        req.getRequestDispatcher("/header").include(req,resp);
        Map<Integer,Integer> cart=(Map<Integer,Integer>)req.getSession().getAttribute("cart");
        List<Book> books=(List<Book>)getServletContext().getAttribute("catalogue");
        double total=0;
        out.println("<h2>Your Shopping Cart</h2><table border='1' cellpadding='10'>");
        out.println("<tr><th>Book</th><th>Quantity</th><th>Subtotal</th><th>Action</th></tr>");
        for(Map.Entry<Integer,Integer> item:cart.entrySet()) {
            for(Book b:books) if(b.getId()==item.getKey()) {
                double sub=b.getPrice()*item.getValue();
                total+=sub;
                out.println("<tr><td>"+b.getTitle()+"</td><td>"+item.getValue()+
                    "</td><td>Rs. "+sub+"</td><td>");
                out.println("<form method='post' action='"+resp.encodeURL("cart")+"'>");
                out.println("<input type='hidden' name='id' value='"+b.getId()+"'>");
                out.println("<input type='hidden' name='action' value='remove'>");
                out.println("<button>Remove</button></form></td></tr>");
            }
        }
        out.println("</table><h3>Total: Rs. "+total+"</h3>");
        if(!cart.isEmpty())
            out.println("<form method='post' action='"+resp.encodeURL("checkout")+"'><button>Checkout</button></form>");
        else out.println("<p>Your cart is empty.</p>");
    }

    protected void doPost(HttpServletRequest req,HttpServletResponse resp)
            throws IOException {
        Map<Integer,Integer> cart=(Map<Integer,Integer>)req.getSession().getAttribute("cart");
        try {
            int id=Integer.parseInt(req.getParameter("id"));
            List<Book> books=(List<Book>)getServletContext().getAttribute("catalogue");
            boolean valid=false;
            for(Book b:books) if(b.getId()==id) valid=true;
            if(!valid) {resp.sendError(404,"Book not found");return;}
            if("add".equals(req.getParameter("action"))) cart.merge(id,1,Integer::sum);
            if("remove".equals(req.getParameter("action"))) cart.remove(id);
        } catch(Exception e) {resp.sendError(400,"Invalid book ID");return;}
        resp.sendRedirect(resp.encodeRedirectURL("cart"));
    }
}
