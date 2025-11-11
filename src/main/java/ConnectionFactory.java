import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/biblioteca";
    private static final String DB_USER = "admin";
    private static final String DB_PASSWORD = "admin";

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

}
