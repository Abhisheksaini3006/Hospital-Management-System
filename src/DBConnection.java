package src;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {
    private DBConnection() {}

    public static Connection getConnection() {
        String url = System.getenv("HOSPITAL_DB_URL");
        String user = System.getenv("HOSPITAL_DB_USER");
        String password = System.getenv("HOSPITAL_DB_PASSWORD");
        if (url == null || url.isEmpty() || user == null || user.isEmpty()
                || password == null || password.isEmpty()) {
            System.err.println("Set HOSPITAL_DB_URL, HOSPITAL_DB_USER and HOSPITAL_DB_PASSWORD.");
            return null;
        }
        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            System.err.println("Database connection failed. Check local configuration.");
            return null;
        }
    }
}
