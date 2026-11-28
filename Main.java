import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static EmployeeService service = new EmployeeService();

    public static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a valid integer.");
            }
        }
    }

    public static double readDouble(String message) {
        while (true) {
            try {
                System.out.print(message);
                double value = Double.parseDouble(sc.nextLine().trim());

                if (value <= 0) {
                    System.out.println("Value must be greater than zero.");
                    continue;
                }

                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a valid number.");
            }
        }
    }

    public static String readString(String message) {
        while (true) {
            System.out.print(message);
            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Input cannot be empty.");
        }
    }

    public static void displayEmployee(Employee emp) {
        System.out.println("--------------------------------");
        System.out.println("Employee ID   : " + emp.getEmployeeId());
        System.out.println("Employee Name : " + emp.getEmployeeName());
        System.out.println("Email         : " + emp.getEmail());
        System.out.println("Department    : " + emp.getDepartment());
        System.out.println("Salary        : " + emp.getSalary());
        System.out.println("--------------------------------");
    }

    public static void displayEmployees(List<Employee> employees) {
        if (employees.isEmpty()) {
            System.out.println("No employee records found.");
            return;
        }

        for (Employee emp : employees) {
            displayEmployee(emp);
        }
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n========== EMPLOYEE MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee Details");
            System.out.println("5. Update Employee Salary");
            System.out.println("6. Delete Employee");
            System.out.println("7. Display Employees by Department");
            System.out.println("8. Display Highest Paid Employee");
            System.out.println("9. Display Average Salary");
            System.out.println("10. Exit");

            choice = readInt("Enter Your Choice: ");

            try {
                switch (choice) {

                    case 1: {
                        String name = readString("Enter Employee Name: ");
                        String email = readString("Enter Email: ");
                        String department = readString("Enter Department: ");
                        double salary = readDouble("Enter Salary: ");

                        Employee emp = new Employee(name, email, department, salary);

                        if (service.addEmployee(emp)) {
                            System.out.println("Employee added successfully.");
                        } else {
                            System.out.println("Employee could not be added.");
                        }
                        break;
                    }

                    case 2: {
                        List<Employee> employees = service.viewAllEmployees();
                        displayEmployees(employees);
                        break;
                    }

                    case 3: {
                        int id = readInt("Enter Employee ID: ");
                        Employee emp = service.searchEmployee(id);

                        if (emp != null) {
                            displayEmployee(emp);
                        } else {
                            System.out.println("Employee not found.");
                        }
                        break;
                    }

                    case 4: {
                        int id = readInt("Enter Employee ID: ");
                        Employee emp = service.searchEmployee(id);

                        if (emp == null) {
                            System.out.println("Employee not found.");
                            break;
                        }

                        System.out.println("Enter New Details:");

                        String name = readString("Enter Employee Name: ");
                        String email = readString("Enter Email: ");
                        String department = readString("Enter Department: ");

                        Employee updatedEmp = new Employee(
                            id, name, email, department, emp.getSalary()
                        );

                        if (service.updateEmployee(updatedEmp)) {
                            System.out.println("Employee details updated successfully.");
                        } else {
                            System.out.println("Employee details could not be updated.");
                        }
                        break;
                    }

                    case 5: {
                        int id = readInt("Enter Employee ID: ");
                        Employee emp = service.searchEmployee(id);

                        if (emp == null) {
                            System.out.println("Employee not found.");
                            break;
                        }

                        double salary = readDouble("Enter New Salary: ");

                        if (service.updateSalary(id, salary)) {
                            System.out.println("Employee salary updated successfully.");
                        } else {
                            System.out.println("Salary could not be updated.");
                        }
                        break;
                    }

                    case 6: {
                        int id = readInt("Enter Employee ID: ");
                        Employee emp = service.searchEmployee(id);

                        if (emp == null) {
                            System.out.println("Employee not found.");
                            break;
                        }

                        if (service.deleteEmployee(id)) {
                            System.out.println("Employee deleted successfully.");
                        } else {
                            System.out.println("Employee could not be deleted.");
                        }
                        break;
                    }

                    case 7: {
                        String department = readString("Enter Department: ");
                        List<Employee> employees =
                            service.displayByDepartment(department);

                        displayEmployees(employees);
                        break;
                    }

                    case 8: {
                        Employee emp = service.highestPaidEmployee();

                        if (emp != null) {
                            System.out.println("Highest Paid Employee:");
                            displayEmployee(emp);
                        } else {
                            System.out.println("No employee records found.");
                        }
                        break;
                    }

                    case 9: {
                        Double average = service.averageSalary();

                        if (average != null) {
                            System.out.printf("Average Salary: %.2f%n", average);
                        } else {
                            System.out.println("No salary records found.");
                        }
                        break;
                    }

                    case 10:
                        System.out.println("Thank you for using Employee Management System.");
                        break;

                    default:
                        System.out.println("Invalid choice! Enter a number between 1 and 10.");
                }

            } catch (SQLException e) {
                System.out.println("Database Error: " + e.getMessage());
            }

        } while (choice != 10);

        sc.close();
    }
}