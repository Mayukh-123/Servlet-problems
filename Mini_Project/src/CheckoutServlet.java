import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.*;

public class CheckoutServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req,HttpServletResponse resp)
            throws ServletException,IOException {
        resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
        Map<Integer,Integer> cart=(Map<Integer,Integer>)req.getSession().getAttribute("cart");
        List<Book> books=(List<Book>)getServletContext().getAttribute("catalogue");
        req.getRequestDispatcher("/header").include(req,resp);
        out.println("<h2>Order Summary</h2>");
        double total=0;
        for(Map.Entry<Integer,Integer> item:cart.entrySet())
            for(Book b:books) if(b.getId()==item.getKey()) {
                double sub=b.getPrice()*item.getValue();
                total+=sub;
                out.println("<p>"+b.getTitle()+" x "+item.getValue()+" = Rs. "+sub+"</p>");
            }
        out.println("<h3>Order Total: Rs. "+total+"</h3>");
        cart.clear();
        out.println("<h3>Checkout successful! Your cart is now empty.</h3>");
        out.println("<a href='"+resp.encodeURL("catalog")+"'>Continue Shopping</a>");
    }
}
