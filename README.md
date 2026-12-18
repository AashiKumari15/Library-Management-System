# Library copy tracker

A librarian can add physical copies, list current borrowers, issue a copy and record its return. Two copies of the same title get different IDs. A NULL borrower means available.

## Run locally

1. Start MySQL Server on localhost port 3306. In MySQL Workbench, connect to that server, open schema.sql and run the entire script once with an account allowed to create a database and table.
2. Open pom.xml as a Maven project in IntelliJ or import an existing Maven project in Eclipse. Select JDK 8 or newer. Let Maven download MySQL Connector/J. Maven only manages the build and driver.
3. In the run configuration for library.Main, set environment variables DB_USER and DB_PASSWORD to your local MySQL username and password. The application account needs SELECT, INSERT and UPDATE on library_demo.books. Keep credentials out of source control.
4. Run Main. If your server uses a different port, edit DbUtil.java.

## Try this demo

- Choose 1 and enter The Hobbit. Choose 2 and note its generated ID.
- Choose 3, enter that ID and Maya. List again to see Issued to Maya.
- Try issuing the same ID to Arun. Expect rejection. List again to confirm Maya is still the borrower.
- Choose 4 and enter the ID. List again to see Available. Now issue it to Arun.
- Exit with 0 and restart. The list should still show Arun.

## Explain the design

Follow option 3 through the code. Main reads input and calls BookService. BookServiceImpl validates the ID and name. It receives a BookDao through its constructor, so a test could supply a fake DAO. JdbcBookDao gets a connection from DbUtil and binds values to a PreparedStatement. For option 2, it maps each ResultSet row to a Book POJO and returns a List<Book>.

**Why put availability in SQL?** Two sessions could both read Available before either writes. The conditional UPDATE checks availability as it changes the row. After the first issue succeeds, the second update matches zero rows. The program uses the affected row count to report the result. Zero can also mean a missing ID, so the message covers both cases.

**What did I learn?** Practice explaining how an interface separates a contract from its implementation, how placeholders keep user input separate from SQL, and how try-with-resources closes JDBC resources even on exceptions.

**What would I improve?** Returning a book clears the current name. To keep history, add a loans table with copy ID, member ID, issue date and return date. Use a transaction if one operation changes both tables.
