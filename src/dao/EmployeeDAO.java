package dao;
import org.example.model.Employee;
import java.util.List;
public interface EmployeeDAO {
    boolean addEmployee(Employee employee);
    Employee getEmployeebyId(int id);
    List<Employee> getAllEmployees();
    boolean updateEmployee(Employee employee);
    boolean deleteEmployee(int id);
}
