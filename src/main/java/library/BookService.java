package library;

import java.sql.SQLException;
import java.util.List;

public interface BookService {
    void add(String title) throws SQLException;
    List<Book> list() throws SQLException;
    boolean issue(int id, String borrower) throws SQLException;
    boolean returnBook(int id) throws SQLException;
}

