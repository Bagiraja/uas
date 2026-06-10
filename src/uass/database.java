package uass;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class database {
    public static Connection connection;

    public static void openConnection() {
        String url = "jdbc:postgresql://localhost:5432/doktergigii";
        String user = "postgres";
        String password = "bagir2027";
        try {
            connection = DriverManager.getConnection(url, user, password);
            System.out.println("Database connected");
        } catch (SQLException ex) {
            System.out.println("Gagal konek database: " + ex.getMessage());
        }
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database closed");
            }
        } catch (SQLException ex) {
            System.out.println("Gagal menutup database: " + ex.getMessage());
        }
    }
}