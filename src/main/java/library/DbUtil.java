package library;

import java.sql.*;

public final class DbUtil {
    private DbUtil() {}

    public static Connection connect() throws SQLException {
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");
        if (user == null || password == null)
            throw new SQLException("Set DB_USER and DB_PASSWORD before running.");
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/library_demo", user, password);
    }
}

