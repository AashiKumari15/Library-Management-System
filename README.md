# Library Management System

A console application for tracking physical library books. A librarian can register copies, check availability, issue a copy to a borrower and record its return. Each copy has its own ID, so two readers can borrow the same title without sharing a single loan record.

**Core Java · JDBC · MySQL · Maven**

## Preventing duplicate loans

If two librarians check availability before either records a loan, both could see the same copy as available. [JdbcBookDao](src/main/java/library/JdbcBookDao.java) checks availability and assigns the borrower in one database operation.

```sql
UPDATE books SET borrower = ? WHERE id = ? AND borrower IS NULL;
```

One updated row means the loan succeeded. Zero means the ID is missing or the copy is already on loan. A second request cannot overwrite the first borrower while the loan is active.

## Code walkthrough

| Component | Responsibility |
| --- | --- |
| [Main](src/main/java/library/Main.java) | Reads console input and displays results. |
| [BookServiceImpl](src/main/java/library/BookServiceImpl.java) | Validates IDs, titles and borrower names. Accepts a BookDao through its constructor so the storage implementation can be replaced for testing. |
| [JdbcBookDao](src/main/java/library/JdbcBookDao.java) | Binds parameters with PreparedStatement, maps rows to Book objects and closes JDBC resources with try-with-resources. |
| [DbUtil](src/main/java/library/DbUtil.java) | Reads credentials from environment variables and opens MySQL connections. |

## Run in Eclipse

1. Install JDK 8 or later and start MySQL Server locally on port 3306.
2. Run [schema.sql](schema.sql) in MySQL Workbench to create the `library_demo` database and its books table.
3. In Eclipse, select **File → Import → Maven → Existing Maven Projects** and choose the folder containing [pom.xml](pom.xml). Maven resolves MySQL Connector/J.
4. In **Run Configurations → Java Application**, select `library.Main` and add `DB_USER` and `DB_PASSWORD` under **Environment**. The application needs SELECT, INSERT and UPDATE permissions on `library_demo.books`.
5. Click **Run** and use the console menu.

## Try a duplicate loan

Add *The Hobbit* with option 1 and list copies with option 2. Use the generated ID throughout this example.

| Action | Expected result |
| --- | --- |
| Issue to Maya (3) | The copy shows “Issued to Maya”. |
| Issue the same copy to Arun (3) | The request fails and Maya remains the borrower. |
| Return the copy (4) | Its status changes to “Available”. |
| Issue to Arun (3), exit (0) and restart | Listing copies shows “Issued to Arun”. |

The application tracks current loans only. A future version could preserve borrowing history in a separate loans table with issue and return dates.

