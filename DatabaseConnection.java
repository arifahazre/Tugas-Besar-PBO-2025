import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Class untuk mengatur koneksi ke database MySQL
 */
public class DatabaseConnection {

    // URL koneksi database
    private static final String URL =
        "jdbc:mysql://localhost:3306/snackbox_db?serverTimezone=UTC";

    // Username dan password database
    private static final String USER = "root";
    private static final String PASS = "";

    // Load driver JDBC MySQL
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("Driver JDBC tidak ditemukan");
        }
    }

    // Method untuk mendapatkan koneksi database
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}