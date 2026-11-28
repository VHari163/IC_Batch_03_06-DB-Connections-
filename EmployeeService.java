import java.sql.SQLException;
import java.util.List;

public class EmployeeService {

    private EmployeeDAO dao = new EmployeeDAO();

    public boolean addEmployee(Employee emp) throws SQLException {
        return dao.addEmployee(emp);
    }

    public List<Employee> viewAllEmployees() throws SQLException {
        return dao.getAllEmployees();
    }

    public Employee searchEmployee(int id) throws SQLException {
        return dao.searchEmployee(id);
    }

    public boolean updateEmployee(Employee emp) throws SQLException {
        return dao.updateEmployee(emp);
    }

    public boolean updateSalary(int id, double salary) throws SQLException {
        return dao.updateSalary(id, salary);
    }

    public boolean deleteEmployee(int id) throws SQLException {
        return dao.deleteEmployee(id);
    }

    public List<Employee> displayByDepartment(String department) throws SQLException {
        return dao.getEmployeesByDepartment(department);
    }

    public Employee highestPaidEmployee() throws SQLException {
        return dao.getHighestPaidEmployee();
    }

    public Double averageSalary() throws SQLException {
        return dao.getAverageSalary();
    }
}