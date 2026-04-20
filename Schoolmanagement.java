 
package schoolmanagement;
import java.sql.*;
import java.util.Scanner;

public class Schoolmanagement {

    static final String DB_URL = "jdbc:mysql://localhost:3306/school?useSSL=false&serverTimezone=UTC";
    static final String USER = "root";
    static final String PASS = "dbms";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {

            while (true) {
                System.out.println("\n===== SCHOOL MANAGEMENT SYSTEM =====");
                System.out.println("1. View Students");
                System.out.println("2. View Teachers");
                System.out.println("3. View Marks");
                System.out.println("4. Add Student");
                System.out.println("5. Update Student Marks");
                System.out.println("6. Delete Student");
                System.out.println("7. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        viewStudents(conn);
                        break;

                    case 2:
                        viewTeachers(conn);
                        break;

                    case 3:
                        viewMarks(conn);
                        break;

                    case 4:
                        addStudent(conn, sc);
                        break;

                    case 5:
                        updateMarks(conn, sc);
                        break;

                    case 6:
                        deleteStudent(conn, sc);
                        break;

                    case 7:
                        System.out.println("Exiting...");
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // VIEW STUDENTS
    static void viewStudents(Connection conn) throws SQLException {
        String sql = "SELECT * FROM student";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        
        
        System.out.println("\n--- Student List ---");
        while (rs.next()) {
            System.out.println(rs.getString("student_id") + " | "
                    + rs.getString("student_name") + " | "
                    + rs.getString("class"));
        }
    }

    // VIEW TEACHERS
    static void viewTeachers(Connection conn) throws SQLException {
        String sql = "SELECT * FROM teacher";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        System.out.println("\n--- Teacher List ---");
        while (rs.next()) {
            System.out.println(rs.getString("teacher_id") + " | "
                    + rs.getString("teacher_name") + " | "
                    + rs.getString("subject"));
        }
    }

    // VIEW MARKS
    static void viewMarks(Connection conn) throws SQLException {
        String sql = "SELECT * FROM marks";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        System.out.println("\n--- Marks List ---");
        while (rs.next()) {
            System.out.println(rs.getString("student_id") + " | "
                    + rs.getString("subject") + " | "
                    + rs.getInt("marks"));
        }
    }

    // ADD STUDENT
    static void addStudent(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter Student ID: ");
        String id = sc.next();

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Class: ");
        String className = sc.next();

        String sql = "INSERT INTO student VALUES (?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, id);
        ps.setString(2, name);
        ps.setString(3, className);

        ps.executeUpdate();
        System.out.println("Student added successfully!");
    }

    // UPDATE MARKS
    static void updateMarks(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter Student ID: ");
        String id = sc.next();

        System.out.print("Enter Subject: ");
        String subject = sc.next();

        System.out.print("Enter New Marks: ");
        int marks = sc.nextInt();

        String sql = "UPDATE marks SET marks=? WHERE student_id=? AND subject=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, marks);
        ps.setString(2, id);
        ps.setString(3, subject);

        int rows = ps.executeUpdate();
        System.out.println(rows + " row(s) updated.");
    }

    // DELETE STUDENT
    static void deleteStudent(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter Student ID: ");
        String id = sc.next();

        String sql = "DELETE FROM student WHERE student_id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, id);

        int rows = ps.executeUpdate();
        System.out.println(rows + " row(s) deleted.");
    }
    
}
