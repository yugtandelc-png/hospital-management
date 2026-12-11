package practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class collegeDB {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/";
        String user = "root";
        String password = "Ybt@180406";

        try {

            // Step 1: Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Create database
            Connection con = DriverManager.getConnection(url, user, password);

            Statement stmt = con.createStatement();

            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS college");

            con.close();

            // Step 3: Connect to college database
            Connection conn = DriverManager.getConnection(
                url + "college", user, password
            );

            Statement st = conn.createStatement();

            System.out.println("Connected to MySQL successfully!");

            // Step 4: Create department table
            st.executeUpdate("""
                CREATE TABLE IF NOT EXISTS department (
                    dept_id INT PRIMARY KEY,
                    dept_name VARCHAR(20)
                )
            """);

            // Step 5: Insert department records
            st.executeUpdate("""
                INSERT IGNORE INTO department VALUES
                (101, 'IT'),
                (102, 'CS'),
                (103, 'IT'),
                (104, 'AIML'),
                (105, 'DS')
            """);

            // Step 6: Create faculty table
            st.executeUpdate("""
                CREATE TABLE IF NOT EXISTS faculty (
                    f_id INT PRIMARY KEY,
                    name VARCHAR(20),
                    email VARCHAR(50),
                    phone BIGINT,
                    dept_id INT,
                    FOREIGN KEY (dept_id)
                    REFERENCES department(dept_id)
                )
            """);

            // Step 7: Insert faculty records
            st.executeUpdate("""
                INSERT IGNORE INTO faculty VALUES
                (201, 'Amit', 'amit@gmail.com', 9876543210, 101),
                (202, 'Rahul', 'rahul@gmail.com', 9876543211, 102),
                (203, 'Priya', 'priya@gmail.com', 9876543212, 103),
                (204, 'Neha', 'neha@gmail.com', 9876543213, 104),
                (205, 'Sneha', 'sneha@gmail.com', 9876543214, 105)
            """);

            // Step 8: Create course table
            st.executeUpdate("""
                CREATE TABLE IF NOT EXISTS course (
                    course_id INT PRIMARY KEY,
                    course_title VARCHAR(20),
                    faculty_id INT,
                    dept_id INT,
                    FOREIGN KEY (faculty_id) REFERENCES faculty(f_id),
                    FOREIGN KEY (dept_id) REFERENCES department(dept_id)
                )
            """);

            // Step 9: Insert course records
            st.executeUpdate("""
                INSERT IGNORE INTO course VALUES
                (1, 'Java', 201, 101),
                (2, 'Python', 202, 102),
                (3, 'DBMS', 203, 103),
                (4, 'AI', 204, 104),
                (5, 'Data Science', 205, 105)
            """);

            // Step 10: Create student table
            st.executeUpdate("""
                CREATE TABLE IF NOT EXISTS student (
                    stu_id INT PRIMARY KEY,
                    name VARCHAR(20),
                    lastname VARCHAR(20),
                    email VARCHAR(50),
                    phone BIGINT,
                    DOB DATE,
                    dept_id INT,
                    FOREIGN KEY (dept_id)
                    REFERENCES department(dept_id)
                )
            """);

            // Step 11: Insert student records
            st.executeUpdate("""
                INSERT IGNORE INTO student VALUES
                (1, 'Aditya', 'Shinde', 'aditya@gmail.com', 9876500001, '2005-01-15', 101),
                (2, 'Rahul', 'Patil', 'rahul@gmail.com', 9876500002, '2004-05-20', 102),
                (3, 'Amit', 'Shah', 'amit@gmail.com', 9876500003, '2005-08-10', 103),
                (4, 'Priya', 'More', 'priya@gmail.com', 9876500004, '2004-12-25', 104),
                (5, 'Neha', 'Jadhav', 'neha@gmail.com', 9876500005, '2005-03-18', 105)
            """);

            System.out.println("All tables created and records inserted!");

            // Step 12: Display table records

            showData(st, "SELECT * FROM department", "DEPARTMENT TABLE");

            showData(st, "SELECT * FROM faculty", "FACULTY TABLE");

            showData(st, "SELECT * FROM course", "COURSE TABLE");

            showData(st, "SELECT * FROM student", "STUDENT TABLE");

            // Step 13: Operators

            showData(st,
                "SELECT * FROM student WHERE dept_id = 101 AND stu_id = 1",
                "AND OPERATOR");

            showData(st,
                "SELECT * FROM student WHERE dept_id = 101 OR dept_id = 102",
                "OR OPERATOR");

            showData(st,
                "SELECT * FROM student WHERE NOT dept_id = 101",
                "NOT OPERATOR");

            showData(st,
                "SELECT * FROM student WHERE stu_id BETWEEN 2 AND 4",
                "BETWEEN OPERATOR");

            showData(st,
                "SELECT * FROM student WHERE dept_id IN (101, 103, 105)",
                "IN OPERATOR");

            showData(st,
                "SELECT * FROM student WHERE name LIKE 'A%'",
                "LIKE OPERATOR - STARTS WITH A");

            showData(st,
                "SELECT * FROM student WHERE name LIKE '%a'",
                "LIKE OPERATOR - ENDS WITH A");

            // Step 14: Aggregate Functions

            showData(st,
                "SELECT COUNT(*) AS total_students FROM student",
                "COUNT FUNCTION");

            showData(st,
                "SELECT SUM(stu_id) AS total_id FROM student",
                "SUM FUNCTION");

            showData(st,
                "SELECT AVG(stu_id) AS average_id FROM student",
                "AVG FUNCTION");

            showData(st,
                "SELECT MAX(stu_id) AS maximum_id FROM student",
                "MAX FUNCTION");

            showData(st,
                "SELECT MIN(stu_id) AS minimum_id FROM student",
                "MIN FUNCTION");

            showData(st, """
                SELECT dept_id, COUNT(*) AS total_students
                FROM student
                GROUP BY dept_id
                """, "GROUP BY");

            showData(st, """
                SELECT dept_id, COUNT(*) AS total_students
                FROM student
                GROUP BY dept_id
                HAVING COUNT(*) >= 1
                """, "HAVING");

            // Step 15: Joins

            showData(st, """
                SELECT student.name, department.dept_name
                FROM student
                INNER JOIN department
                ON student.dept_id = department.dept_id
                """, "INNER JOIN");

            showData(st, """
                SELECT student.name, department.dept_name
                FROM student
                LEFT JOIN department
                ON student.dept_id = department.dept_id
                """, "LEFT JOIN");

            showData(st, """
                SELECT student.name, department.dept_name
                FROM student
                RIGHT JOIN department
                ON student.dept_id = department.dept_id
                """, "RIGHT JOIN");

            showData(st, """
                SELECT student.name, department.dept_name
                FROM student
                CROSS JOIN department
                """, "CROSS JOIN");

            // Step 16: Multiple Table Join

            showData(st, """
                SELECT
                    student.name AS student_name,
                    department.dept_name,
                    course.course_title,
                    faculty.name AS faculty_name
                FROM student
                INNER JOIN department
                ON student.dept_id = department.dept_id
                INNER JOIN course
                ON department.dept_id = course.dept_id
                INNER JOIN faculty
                ON course.faculty_id = faculty.f_id
                """, "MULTIPLE TABLE JOIN");

            // Step 17: Close connection
            st.close();
            conn.close();

            System.out.println("\nAll SQL queries executed successfully!");

        } catch (ClassNotFoundException e) {

            System.out.println("MySQL Driver not found!");
            e.printStackTrace();

        } catch (SQLException e) {

            System.out.println("Database error!");
            e.printStackTrace();
        }
    }

    // Method to display SQL query results
    public static void showData(
        Statement st, String query, String title
    ) throws SQLException {

        System.out.println("\n========== " + title + " ==========");

        try (ResultSet rs = st.executeQuery(query)) {

            int columns = rs.getMetaData().getColumnCount();

            for (int i = 1; i <= columns; i++) {
                System.out.print(
                    rs.getMetaData().getColumnName(i) + "\t"
                );
            }

            System.out.println();

            while (rs.next()) {

                for (int i = 1; i <= columns; i++) {
                    System.out.print(rs.getString(i) + "\t");
                }

                System.out.println();
            }
        }
    }
}
