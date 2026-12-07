
import java.sql.*;

public class EmployeeDAO {

    public void addEmployee(Employee e) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO employees(name,email,department,salary) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, e.name);
            ps.setString(2, e.email);
            ps.setString(3, e.department);
            ps.setDouble(4, e.salary);

            ps.executeUpdate();
            System.out.println("Employee Added Successfully!");
            con.close();

        } catch (Exception ex) {
            System.out.println(ex);
        }
    }

    public void viewEmployees() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM employees");

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Salary: " + rs.getDouble("salary"));
                System.out.println("----------------");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void updateEmployee(int id, String name, String email,
                               String department, double salary) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE employees SET name=?, email=?, department=?, salary=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, department);
            ps.setDouble(4, salary);
            ps.setInt(5, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Employee Updated Successfully!");
            else
                System.out.println("Employee Not Found!");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void deleteEmployee(int id) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM employees WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Employee Deleted Successfully!");
            else
                System.out.println("Employee Not Found!");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

