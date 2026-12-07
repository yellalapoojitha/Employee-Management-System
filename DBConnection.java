import java.sql.*;

public class DBConnection {

    public static Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3306/employee_db";
        String user = "root";
        String password = "Poojitha@123";

        return DriverManager.getConnection(url, user, password);
    }
}
