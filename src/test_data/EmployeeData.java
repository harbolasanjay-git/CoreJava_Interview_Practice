package test_data;

import java.util.ArrayList;
import java.util.List;
import models.Employee;

public class EmployeeData {
    private List<Employee> employeeList = new ArrayList<>();

    public List<Employee> uniqueEmployeeList(){
        employeeList.add(new Employee(101,"Rakesh", 35,179000.79));
        employeeList.add(new Employee(102,"Harshil", 5,279000.59));
        employeeList.add(new Employee(104,"Sanjay", 38,158000.80));
        employeeList.add(new Employee(105,"Deepak", 40,145000.90));
        employeeList.add(new Employee(103,"Mandeep", 11,249000.79));
        return employeeList;
    }

    public List<Employee> sameAgeSalEmployeeList(){
        employeeList.add(new Employee(101,"Rakesh", 35,179000.79));
        employeeList.add(new Employee(102,"Harshil", 5,279000.59));
        employeeList.add(new Employee(104,"Sanjay", 35,158000.80));
        employeeList.add(new Employee(105,"Deepak", 40,158000.90));
        employeeList.add(new Employee(103,"Mandeep", 11,249000.79));
        return employeeList;
    }
}
