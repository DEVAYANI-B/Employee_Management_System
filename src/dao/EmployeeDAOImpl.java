package dao;

import org.example.model.Employee;
import java.sql.*;
import java.util.*;


public class EmployeeDAOImpl implements EmployeeDAO {
    private Connection connection;

    public EmployeeDAOImpl() {
        this.connection = DBConnection.getConnection();

    }

    @Override
    public boolean addEmployee(Employee employee) {
        String sql = "INSERT INTO employee(id,name,age,department) VALUES (?,?,?,?)";

        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, employee.getId());
            statement.setString(2, employee.getName());
            statement.setInt(3, employee.getAge());
            statement.setString(4, employee.getDepartment());
            int rows = statement.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Add Employee Failed:" + e.getMessage());
            return false;
        }
    }
    @Override
    public Employee getEmployeebyId(int id){
        String sql="SELECT * FROM employee WHERE id=?";
        try{
            PreparedStatement statement=connection.prepareStatement(sql);
            statement.setInt(1,id);
            ResultSet rs=statement.executeQuery();
            if(rs.next()){
                return new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("department")

                );
            }
        }
            catch(SQLException e){
                System.out.println("Get Employee failed:"+ e.getMessage());

            }
            return null;

    }
    @Override
    public List<Employee> getAllEmployees(){
        List<Employee> employees=new ArrayList<>();
        String sql="SELECT * FROM employee";
        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                Employee employee = new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("department")
                );
                employees.add(employee);
            }
        }
         catch(SQLException e){
                System.out.println("getAllEmployees failed:"+ e.getMessage());

            }
        return employees;

    }
    @Override
    public boolean updateEmployee(Employee employee){
        String sql="UPDATE employee SET name=?,age=?,department=? WHERE id=? ";

        try{
            PreparedStatement statement=connection.prepareStatement(sql);

            statement.setString(1,employee.getName());
            statement.setInt(2,employee.getAge());
            statement.setString(3,employee.getDepartment());
            statement.setInt(4,employee.getId());

            int rows=statement.executeUpdate();
            return rows>0;
        }
        catch(SQLException e){
            System.out.println("UpdateEmployee failed:"+e.getMessage());
            return false;
        }
    }
    @Override
    public boolean deleteEmployee(int id){
        String sql="DELETE FROM employee WHERE id=?";
        try{
            PreparedStatement statement=connection.prepareStatement(sql);
            statement.setInt(1,id);
            int rows=statement.executeUpdate();
            return rows>0;


        }
        catch(SQLException e){
            System.out.println("DeleteEmployee Failed:"+e.getMessage());
            return false;
        }
    }
}