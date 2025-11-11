import org.json.JSONArray;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/V1/book")
public class BookServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json;charset=UTF-8");
        try {
            List<Book> bookList = new BookDAO().findAll();
            JSONArray arr = new JSONArray();

        } catch (Exception ex) {
            resp.sendError(500, ex.getMessage());
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            Book newBook = new Book();
            newBook.setTitle(req.getParameter("title"));
            newBook.setAutor(req.getParameter("author"));
            newBook.setYear(Integer.parseInt(req.getParameter("year")));
            new BookDAO().insert(newBook);
            resp.sendRedirect("lista.jsp");
        } catch (Exception ex) {
            resp.sendError(500, ex.getMessage());
        }
    }

}
