package library;

import java.sql.SQLException;
import java.util.List;

public interface BookDao {
    void insert(String title) throws SQLException;
    List<Book> findAll() throws SQLException;
    boolean issue(int id, String borrower) throws SQLException;
    boolean returnBook(int id) throws SQLException;
}

