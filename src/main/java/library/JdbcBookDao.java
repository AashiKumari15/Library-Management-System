package library;

import java.sql.*;
import java.util.*;

public class JdbcBookDao implements BookDao {
    @Override
    public void insert(String title) throws SQLException {
        String sql = "INSERT INTO books(title) VALUES (?)";
        try (Connection con = DbUtil.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, title);
            ps.executeUpdate();
        }
    }

    @Override
    public List<Book> findAll() throws SQLException {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT id, title, borrower FROM books ORDER BY id";
        try (Connection con = DbUtil.connect();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Book book = new Book();
                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("title"));
                book.setBorrower(rs.getString("borrower"));
                books.add(book);
            }
        }
        return books;
    }

    @Override
    public boolean issue(int id, String borrower) throws SQLException {
        // Check availability and change the row in one statement.
        String sql = "UPDATE books SET borrower = ? WHERE id = ? AND borrower IS NULL";
        try (Connection con = DbUtil.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, borrower);
            ps.setInt(2, id);
            return ps.executeUpdate() == 1;
        }
    }

    @Override
    public boolean returnBook(int id) throws SQLException {
        String sql = "UPDATE books SET borrower = NULL WHERE id = ? AND borrower IS NOT NULL";
        try (Connection con = DbUtil.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        }
    }
}

