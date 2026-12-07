
import java.sql.*;
import java.util.Scanner;

public class Main {

    static final String URL =
        "jdbc:mysql://localhost:3306/employee_db";

    static final String USER = "root";
    static final String PASSWORD = "Poojitha@123";

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try (Connection con =
             DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.println("MySQL Connected Successfully!");

            int choice;

            do {
                System.out.println("\n================================");
                System.out.println("   EMPLOYEE MANAGEMENT SYSTEM");
                System.out.println("================================");
                System.out.println("1. Add Employee");
                System.out.println("2. View Employees");
                System.out.println("3. Update Employee");
                System.out.println("4. Delete Employee");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");

                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        addEmployee(con);
                        break;

                    case 2:
                        viewEmployees(con);
                        break;

                    case 3:
                        updateEmployee(con);
                        break;

                    case 4:
                        deleteEmployee(con);
                        break;

                    case 5:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 5);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ADD EMPLOYEE
    static void addEmployee(Connection con) throws SQLException {

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();

        String sql = "INSERT INTO employees "
            + "(name, email, department, salary) VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, department);
            ps.setDouble(4, salary);

            ps.executeUpdate();

            System.out.println("Employee Added Successfully!");
        }
    }

    // VIEW EMPLOYEES
    static void viewEmployees(Connection con) throws SQLException {

        String sql = "SELECT * FROM employees";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n===== EMPLOYEE DETAILS =====");

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Department: "
                    + rs.getString("department"));
                System.out.println("Salary: " + rs.getDouble("salary"));

                System.out.println("-------------------------");
            }
        }
    }

    // UPDATE EMPLOYEE
    static void updateEmployee(Connection con) throws SQLException {

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Department: ");
        String department = sc.nextLine();

        System.out.print("Enter New Salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();

        String sql = "UPDATE employees SET department=?, salary=? "
            + "WHERE id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, department);
            ps.setDouble(2, salary);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee Updated Successfully!");
            } else {
                System.out.println("Employee ID Not Found!");
            }
        }
    }

    // DELETE EMPLOYEE
    static void deleteEmployee(Connection con) throws SQLException {

        System.out.print("Enter Employee ID to Delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        String sql = "DELETE FROM employees WHERE id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee Deleted Successfully!");
            } else {
                System.out.println("Employee ID Not Found!");
            }
        }
    }
}

