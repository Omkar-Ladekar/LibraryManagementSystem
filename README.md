Library Management System (Java Swing + MySQL) - Starter Project
---------------------------------------------------------------

What this ZIP contains
- Source code (Swing UI, DAO, models, DB util)
- SQL script to create the database and initial data (sql/library_db.sql)
- lib/README.txt — explains which JARs to add (MySQL JDBC + rs2xml)
- Instructions below to run the project in VS Code or Eclipse.

Important: This ZIP does NOT include the MySQL JDBC driver and rs2xml.jar due to licensing. Please download and add them to the project's lib/ folder as instructed below.

How to set up and run (VS Code)
1. Extract the ZIP and open the folder in VS Code.
2. Install Java extensions (Extension Pack for Java).
3. Download and copy these JARs into the lib/ directory:
   - MySQL Connector/J (mysql-connector-java-8.x.x.jar)
     https://dev.mysql.com/downloads/connector/j/
   - rs2xml.jar (for displaying ResultSet in JTable; optional)
     (search for "rs2xml.jar" online)
4. In VS Code, open the Java Projects view -> Referenced Libraries -> Add JARs -> select the two JARs you added.
5. Create the database:
   - Open sql/library_db.sql in MySQL Workbench and run it to create `library_db` and tables.
6. Edit DB credentials in src/com/lms/dao/DBConnection.java (username/password).
7. Run the project:
   - Open src/com/lms/ui/LoginFrame.java and Run Java (right-click -> Run Java).
   - Login credentials (seeded): username=admin, password=admin123

Files include:
- src/com/lms/ui/LoginFrame.java  (simple login to open Dashboard)
- src/com/lms/ui/Dashboard.java  (main menu with Manage Books)
- src/com/lms/ui/ManageBooks.java (simple CRUD Swing UI for books, uses BookDAO)
- src/com/lms/dao/DBConnection.java (JDBC connection helper)
- src/com/lms/dao/BookDAO.java     (basic DAO for books)
- src/com/lms/model/Book.java      (POJO)
- sql/library_db.sql               (SQL to create DB and sample data)

If you want, I can produce a variant that includes a runnable JAR and the JDBC driver bundled (if you confirm).
