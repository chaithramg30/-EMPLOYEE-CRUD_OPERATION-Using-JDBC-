package CRUD_Operation;

import java.util.Scanner;
import  CRUD_Operation.*;

public class CRUDApp {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        while (true) {
            System.out.println("\n==== Employee CRUD Application ====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employee");
            System.out.println("3. View All Employees");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();
                    service.addEmployee(new Employee(id, name, salary));
                    break;
                case 2:
                    System.out.print("Enter ID: ");
                    service.viewEmployee(sc.nextInt());
                    break;
                case 3:
                    service.viewAllEmployees();
                    break;
                case 4:
                    System.out.print("Enter ID to update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();
                    System.out.print("Enter New Salary: ");
                    double newSalary = sc.nextDouble();
                    service.updateEmployee(new Employee(uid, newName, newSalary));
                    break;
                case 5:
                    System.out.print("Enter ID to delete: ");
                    service.deleteEmployee(sc.nextInt());
                    break;
                case 6:
                    System.out.println("Exiting...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}