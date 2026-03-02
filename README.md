Project Description

The Console-Based Library Management System is a Java application designed to manage basic library operations such as adding books, registering members, borrowing and returning books, and viewing statistics.
The system uses Object-Oriented Programming (OOP) principles and file handling to store and retrieve data.

Technologies Used

Java (JDK 8+)
ArrayList (Java Collections Framework)
File Handling (FileReader, FileWriter)
Java Time API (LocalDate, ChronoUnit)
Command Line Interface (CLI)

Project Structure
week3-library-system/
│── src/
│   └── main/
│       └── java/
│           └── library/
│               ├── Main.java
│               ├── Book.java
│               ├── Member.java
│               ├── Library.java
│               └── FileHandler.java
│── data/
│   ├── books.txt
│   └── members.txt
│── README.md
│── .gitignore
└── pom.xml

Features

Add new books
View all books
Search books by title or author
Register new members
Borrow books with due date tracking
Return books with overdue fine calculation
View library statistics
File-based data persistence
Input validation and exception handling

How to Compile and Run

Step 1: Navigate to Project Root
Open Command Prompt and go to the project folder.
Step 2: Compile
javac -d bin src/main/java/library/*.java
Step 3: Run
java -cp bin library.Main

Author

Kavyasree G
B.Tech Computer Science Engineering