import java.sql.*;

public class EmployeeDAO {

    public static void addEmployee(Employee e) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO employee VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, e.id);
            ps.setString(2, e.name);
            ps.setString(3, e.department);
            ps.setDouble(4, e.salary);

            ps.executeUpdate();
            System.out.println("Employee Added!");

            con.close();
        } catch (Exception ex) {
            System.out.println(ex);
        }
    }
}
// View Employees
public static void viewEmployees() {
    try {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM employee");

        while (rs.next()) {
            System.out.println(
                rs.getInt("id") + " " +
                rs.getString("name") + " " +
                rs.getString("department") + " " +
                rs.getDouble("salary")
            );
        }
        con.close();
    } catch (Exception e) {
        System.out.println(e);
    }
}

// Update Employee
public static void updateEmployee(int id, double salary) {
    try {
        Connection con = DBConnection.getConnection();
        String sql = "UPDATE employee SET salary=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setDouble(1, salary);
        ps.setInt(2, id);
        ps.executeUpdate();

        System.out.println("Employee Updated!");
        con.close();
    } catch (Exception e) {
        System.out.println(e);
    }
}

// Delete Employee
public static void deleteEmployee(int id) {
    try {
        Connection con = DBConnection.getConnection();
        String sql = "DELETE FROM employee WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);
        ps.executeUpdate();

        System.out.println("Employee Deleted!");
        con.close();
    } catch (Exception e) {
        System.out.println(e);
    }
}
