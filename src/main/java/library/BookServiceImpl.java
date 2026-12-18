package library;

import java.sql.SQLException;
import java.util.List;

public class BookServiceImpl implements BookService {
    private final BookDao dao;

    public BookServiceImpl(BookDao dao) {
        this.dao = dao;
    }

    private String validate(String value, int limit) {
        if (value == null || value.trim().isEmpty() || value.trim().length() > limit)
            throw new IllegalArgumentException("Enter 1 to " + limit + " characters.");
        return value.trim();
    }

    private void checkId(int id) {
        if (id <= 0) throw new IllegalArgumentException("ID must be positive.");
    }

    @Override
    public void add(String title) throws SQLException {
        dao.insert(validate(title, 150));
    }

    @Override
    public List<Book> list() throws SQLException {
        return dao.findAll();
    }

    @Override
    public boolean issue(int id, String borrower) throws SQLException {
        checkId(id);
        return dao.issue(id, validate(borrower, 80));
    }

    @Override
    public boolean returnBook(int id) throws SQLException {
        checkId(id);
        return dao.returnBook(id);
    }
}

