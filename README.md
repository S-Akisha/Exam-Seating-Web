# Exam Seating Arrangement and Hall Ticket Generator

## 📌 About the Project

The **Exam Seating Arrangement and Hall Ticket Generator** is a web-based application developed using Java Servlets, HTML, CSS, and MySQL. It helps administrators manage student details, examinations, classrooms, and seating arrangements efficiently.

The system also generates hall tickets for students and provides examination-related reports, reducing manual work and improving accuracy in examination management.

## ✨ Features

- **Admin Login:** Secure administrator login.
- **Student Management:** Add, update, delete, and view student details.
- **Exam Management:** Manage examination details, subjects, dates, and sessions.
- **Room Management:** Maintain classroom details and seating capacity.
- **Seat Allocation:** Manage and view student seating arrangements.
- **Hall Ticket Generation:** Generate hall tickets containing student and examination details.
- **Reports:** Generate and view examination seating reports.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Java Servlets | Server-side processing |
| HTML | Web page structure |
| CSS | Web page styling |
| MySQL | Database management |
| Apache Tomcat 9 | Web server |
| JDBC | Database connectivity |
| MySQL Connector/J | MySQL connectivity |

## 💻 Software Requirements

- JDK 11
- Apache Tomcat 9
- MySQL Server 8.0
- Visual Studio Code or Eclipse
- Web browser

## 📂 Project Structure

```text
ExamSeatingWeb/
│
├── src/
│   ├── database/
│   │   └── DBConnection.java
│   │
│   └── servlet/
│       ├── LoginServlet.java
│       ├── StudentServlet.java
│       ├── ExamServlet.java
│       ├── RoomServlet.java
│       ├── SeatAllocationServlet.java
│       ├── HallTicketServlet.java
│       └── ...other servlets
│
├── web/
│   ├── WEB-INF/
│   │   ├── lib/
│   │   └── web.xml
│   │
│   ├── login.html
│   ├── dashboard.html
│   ├── student.html
│   ├── exam.html
│   ├── room.html
│   ├── seatallocation.html
│   ├── hallticket.html
│   ├── report.html
│   └── ...other web pages
│
└── .gitignore
```

## ⚙️ Installation and Setup

1. Clone or download this repository.
2. Install JDK 11, Apache Tomcat 9, and MySQL Server.
3. Create a MySQL database named `exam_seating`.
4. Configure the database connection using the `DB_USERNAME` and `DB_PASSWORD` environment variables.
5. Configure Apache Tomcat and deploy the project.
6. Start the MySQL server and Apache Tomcat.
7. Open the application in your browser:

```text
http://localhost:8080/ExamSeatingWeb/login.html
```

## 🔐 Database Configuration

The application uses environment variables for database credentials instead of storing the password directly in the Java source code.

Configure:

- `DB_USERNAME` – MySQL username
- `DB_PASSWORD` – MySQL password

Do not upload database passwords or other private credentials to GitHub.

## 🎯 Project Objective

To simplify examination management by providing a centralized web application for student information, examination scheduling, classroom management, automated seat allocation, hall ticket generation, and report management.

## 👩‍💻 Developer

**S-Akisha**

## 📄 License

This project is developed for academic and educational purposes.
