package CRUD_Operation;

import java.util.List;
import CRUD_Operation.*;

public class EmployeeService {
    private EmployeeDAO dao = new EmployeeDAO();

    public void addEmployee(Employee emp) throws Exception {
        int rows = dao.addEmployee(emp);
        if (rows > 0) {
            System.out.println("Employee added successfully!");
        } else {
            System.out.println("Failed to add employee.");
        }
    }

    public void viewEmployee(int id) throws Exception {
        Employee emp = dao.getEmployeeById(id);
        if (emp != null) {
            System.out.println(emp);
        } else {
            System.out.println("Employee not found.");
        }
    }

    public void viewAllEmployees() throws Exception {
        List<Employee> list = dao.getAllEmployees();
        if (list.isEmpty()) {
            System.out.println("No employees found.");
        } else {
            for (Employee e : list) {
                System.out.println(e);
            }
        }
    }

    public void updateEmployee(Employee emp) throws Exception {
        int rows = dao.updateEmployee(emp);
        if (rows > 0) {
            System.out.println("Employee updated successfully!");
        } else {
            System.out.println("Update failed.");
        }
    }

    public void deleteEmployee(int id) throws Exception {
        int rows = dao.deleteEmployee(id);
        if (rows > 0) {
            System.out.println("Employee deleted successfully!");
        } else {
            System.out.println("Delete failed.");
        }
    }
}