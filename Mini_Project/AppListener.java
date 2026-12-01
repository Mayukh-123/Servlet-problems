import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class AppListener implements ServletContextListener, HttpSessionListener {
    private static final AtomicInteger active = new AtomicInteger();

    public void contextInitialized(ServletContextEvent e) {
        List<Book> books = new ArrayList<>();
        books.add(new Book(1,"Head First Java","Kathy Sierra",650));
        books.add(new Book(2,"Effective Java","Joshua Bloch",720));
        books.add(new Book(3,"Clean Code","Robert Martin",590));
        e.getServletContext().setAttribute("catalogue",books);
        e.getServletContext().setAttribute("activeUsers",0);
        e.getServletContext().setAttribute("visits",new AtomicInteger());
        System.out.println("BookStore started");
    }

    public void contextDestroyed(ServletContextEvent e) {
        System.out.println("BookStore stopped");
    }

    public void sessionCreated(HttpSessionEvent e) {
        int n=active.incrementAndGet();
        e.getSession().getServletContext().setAttribute("activeUsers",n);
    }

    public void sessionDestroyed(HttpSessionEvent e) {
        int n=active.decrementAndGet();
        e.getSession().getServletContext().setAttribute("activeUsers",n);
    }
}
