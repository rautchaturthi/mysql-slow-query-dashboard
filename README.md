# MySQL Slow Query Monitoring Dashboard

A Java-based desktop application that monitors MySQL database performance by displaying slow query statistics and the most expensive SQL statements in a simple dashboard.

## Project Overview

The MySQL Slow Query Monitoring Dashboard connects to MySQL using JDBC and retrieves query performance information from MySQL's `performance_schema`.

It provides a graphical interface built using Java Swing, allowing users to monitor slow queries and identify SQL statements that consume the most execution time.

## Features

- **MySQL Database Connection:** Connects to MySQL using JDBC.
- **Slow Query Monitoring:** Displays the total slow-query count reported by MySQL.
- **Top 5 Expensive Queries:** Shows the five statements with the highest accumulated execution time.
- **Performance Metrics:** Displays execution count, average execution time, maximum execution time, and total execution time.
- **Automatic Refresh:** Updates dashboard information every 30 seconds.
- **Manual Refresh:** Allows users to refresh the dashboard whenever required.
- **Graphical User Interface:** Displays monitoring results in a Java Swing table.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Application development |
| JDBC | Database connectivity |
| MySQL 8.0 | Database |
| MySQL Performance Schema | Query performance monitoring |
| Java Swing | Dashboard interface |
| Maven | Dependency and build management |
| MySQL Connector/J | MySQL JDBC driver |
| IntelliJ IDEA | Development environment |

## Project Structure

```text
SlowQueryDashboard/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── slowquery/
│                   ├── connection/
│                   │   └── DBConnection.java
│                   ├── dao/
│                   │   └── QueryDAO.java
│                   ├── model/
│                   │   └── QueryInfo.java
│                   ├── service/
│                   │   └── QueryService.java
│                   ├── ui/
│                   │   └── Dashboard.java
│                   └── Main.java
│
├── pom.xml
├── .gitignore
└── README.md
```

## Prerequisites

Before running the application, make sure you have:

- Java JDK 21 or later
- MySQL Server 8.0 or compatible version
- IntelliJ IDEA or another Java IDE
- Maven
- MySQL Workbench (optional, for database administration)

## Database Configuration

The application uses MySQL's built-in `performance_schema`.

Make sure Performance Schema is enabled in your MySQL server configuration.

The application reads database connection details from environment variables.

| Environment Variable | Description |
|---|---|
| `DB_URL` | MySQL JDBC connection URL |
| `DB_USER` | MySQL username |
| `DB_PASSWORD` | MySQL password |

Example configuration:

```text
DB_URL=jdbc:mysql://localhost:3306/performance_schema?serverTimezone=UTC
DB_USER=root
DB_PASSWORD=your_mysql_password
```

Replace the example password with your own MySQL password.

**Security Note:** Do not hardcode database credentials in the source code or upload passwords to GitHub.

## How to Run

1. Clone the repository:

```bash
git clone https://github.com/YOUR-USERNAME/mysql-slow-query-dashboard.git
```

2. Open the project in IntelliJ IDEA.

3. Configure the required environment variables in your run configuration.

4. Allow Maven to download the required dependencies.

5. Run the `Main.java` file.

6. The dashboard will connect to MySQL and display the monitoring results.

## Build Executable JAR

To package the application, open the terminal in the project directory and execute:

```bash
mvn clean package
```

After a successful build, the executable JAR will be generated inside the `target` directory:

```text
target/slow-query-dashboard.jar
```

Run it using:

```bash
java -jar target/slow-query-dashboard.jar
```

Make sure the required database environment variables are configured before launching the JAR.

## Performance Metrics

The dashboard displays the following information:

- **Slow Query Count:** The server-wide slow-query counter reported by MySQL.
- **Execution Count:** Number of executions recorded for a statement digest.
- **Average Execution Time:** Average time taken per execution.
- **Maximum Execution Time:** Highest recorded execution time for a statement digest.
- **Total Execution Time:** Accumulated execution time for a statement digest.

The top five statements are selected based on their accumulated execution time.

## Future Enhancements

- Add graphical charts for query performance.
- Provide date-wise query monitoring.
- Add query filtering and search functionality.
- Export performance reports.
- Add configurable refresh intervals.

## Author

**Chaturthi Raut**

## License

This project is developed for educational and learning purposes.
