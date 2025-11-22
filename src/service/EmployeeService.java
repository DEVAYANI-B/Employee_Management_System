package service;

import java.util.List;
import dao.EmployeeDAO;
import org.example.model.Employee;

public class EmployeeService {
    private EmployeeDAO employeeDAO;

    public EmployeeService(EmployeeDAO employeeDAO){
        this.employeeDAO=employeeDAO;


    }
    public boolean addEmployee(Employee employee){
        if(employee.getAge() <0){
            throw new IllegalArgumentException("Age cannot be negative");

        }
        return employeeDAO.addEmployee(employee);

    }
    public Employee getEmployeebyId(int id){
        return employeeDAO.getEmployeebyId(id);
    }
    public List<Employee> getAllEmployees(){
        return employeeDAO.getAllEmployees();
    }
    public boolean updateEmployee(Employee employee){
         return employeeDAO.updateEmployee(employee);

    }
    public boolean deleteEmployee(int id){
         return employeeDAO.deleteEmployee(id);
    }


}
