package org.example;

import service.EmployeeService;
import org.example.model.Employee;
import dao.EmployeeDAO;
import dao.EmployeeDAOImpl;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        EmployeeDAO employeeDAO=new EmployeeDAOImpl();
        EmployeeService service=new EmployeeService(employeeDAO);
        Scanner sc=new Scanner(System.in);

        System.out.println("===Employee Management System");

        while(true){
            System.out.println("\n1.Add Employee");
            System.out.println("2.Get Employee By Id");
            System.out.println("3.Get All Employees");
            System.out.println("4.Update Employee");
            System.out.println("5.Delete Employee");
            System.out.println("6.Exit");

            int choice=sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1:
                    System.out.print("Enter ID:");
                    int id=sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name:");
                    String name=sc.nextLine();

                    System.out.print("Enter Age:");
                    int age=sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Department:");
                    String department=sc.nextLine();

                    Employee e=new Employee(id,name,age,department);

                    if(service.addEmployee(e)){
                        System.out.println("Employee added successfully");
                    }
                    else{
                        System.out.println("Failed to add employee");
                    }
                    break;
                case 2:
                    System.out.print("Enter id:");
                    int empid=sc.nextInt();
                    Employee emp=service.getEmployeebyId(empid);

                    if(emp!=null){
                        System.out.print(emp);
                    }
                    else{
                        System.out.print("Employee not found");

                    }
                    break;
                case 3:
                    List<Employee> list=service.getAllEmployees();

                    if(list.isEmpty()){
                        System.out.print("No Employees found");
                    }
                    else{
                        for(Employee em:list){
                            System.out.println(em);
                        }
                    }
                    break;
                case 4:
                    System.out.print("Enter emp id to update: ");
                    int updateid=sc.nextInt();
                    sc.nextLine();

                    Employee oldemp=service.getEmployeebyId(updateid);

                    if(oldemp==null){
                        System.out.print("Employee not found");
                        break;
                    }
                    System.out.print("Enter new name:");
                    String newname=sc.nextLine();
                    System.out.print("Enter new age:");
                    int newage=sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter new department:");
                    String newdept=sc.nextLine();

                    oldemp.setName(newname);
                    oldemp.setAge(newage);
                    oldemp.setDepartment(newdept);

                    if(service.updateEmployee(oldemp)){
                        System.out.println("Employee details updated successfully");

                    }
                    else{
                        System.out.println("Failed to update employee details");
                    }
                    break;
                case 5:
                    System.out.print("Enter employee id to delete:");
                    int delid=sc.nextInt();

                    if(service.deleteEmployee(delid)){
                        System.out.println("Employee deleted successfully");
                    }
                    else{
                        System.out.println("Failed to delete employee");
                    }
                    break;
                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice,try again!");



            }

        }



    }
}