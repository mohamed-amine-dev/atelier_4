package ma.fstt.atelier4;

import java.io.*;

import jakarta.ejb.EJB;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/hello-servlet")
public class HelloServlet extends HttpServlet {
    private String message;

    @EJB
    private PersonServiceRemote personService;

    public void init() {
        message = "Hello World!";
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html; charset=UTF-8");

        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>" + message + "</h1>");

        // Use the EJB service to create/list persons (demo)
        try {
            if (personService != null) {
                if (personService.listPersons().isEmpty()) {
                    personService.createPerson("Alice", "alice@example.com");
                    personService.createPerson("Bob", "bob@example.com");
                }

                out.println("<h2>Persons</h2>");
                out.println("<ul>");
                for (Person p : personService.listPersons()) {
                    out.printf("<li>%s (&lt;%s&gt;)</li>", p.getName(), p.getEmail());
                }
                out.println("</ul>");
            } else {
                out.println("<p><em>Person service not available (EJB not injected). Deploy in a Jakarta EE server to enable EJBs.</em></p>");
            }
        } catch (Exception ex) {
            out.println("<p><strong>Error:</strong> " + ex.getMessage() + "</p>");
            ex.printStackTrace(out);
        }

        out.println("</body></html>");
    }

    public void destroy() {
    }
}