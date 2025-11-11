import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {
    public static final String INSERT = "INSERT INTO public.book (title, author, year) VALUES (?,?,?)";
    public static final String FIND_ALL = "SELECT * FROM public.book ORDER BY id";

    public List<Book> findAll() throws Exception {
        List<Book> bookList = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement pstm = conn.prepareStatement(FIND_ALL)) {
            ResultSet rs = pstm.executeQuery();

            while (rs.next()) {
                Book bookEntity = new Book();
                bookEntity.setId(rs.getInt("id"));
                bookEntity.setTitle(rs.getString("title"));
                bookEntity.setAutor(rs.getString("author"));
                bookEntity.setYear(rs.getInt("year"));
                bookList.add(bookEntity);
            }
        }

        return bookList;
    }

    public void insert(Book book) throws Exception {
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT)) {

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAutor());
            ps.setInt(3, book.getYear());
            ps.executeUpdate();
        }
    }
}
