
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        while (true) {
            System.out.println("\n--- Employee Management System ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Email: ");
                String email = sc.nextLine();

                System.out.print("Enter Department: ");
                String dept = sc.nextLine();

                System.out.print("Enter Salary: ");
                double salary = sc.nextDouble();

                Employee e = new Employee(0, name, email, dept, salary);
                dao.addEmployee(e);
            }

            else if (choice == 2) {
                dao.viewEmployees();
            }

            else if (choice == 3) {
                System.out.print("Enter Employee ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Name: ");
                String name = sc.nextLine();

                System.out.print("Enter New Email: ");
                String email = sc.nextLine();

                System.out.print("Enter New Department: ");
                String dept = sc.nextLine();

                System.out.print("Enter New Salary: ");
                double salary = sc.nextDouble();

                dao.updateEmployee(id, name, email, dept, salary);
            }

            else if (choice == 4) {
                System.out.print("Enter Employee ID to Delete: ");
                int id = sc.nextInt();

                dao.deleteEmployee(id);
            }

            else if (choice == 5) {
                System.out.println("Thank You!");
                break;
            }

            else {
                System.out.println("Invalid Choice!");
            }
        }

        sc.close();
    }
}


