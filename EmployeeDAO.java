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
