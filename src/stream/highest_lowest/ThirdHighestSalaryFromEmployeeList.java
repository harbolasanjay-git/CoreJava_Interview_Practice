package stream.highest_lowest;

import models.Employee;
import test_data.EmployeeData;

import java.util.Comparator;
import java.util.List;

public class ThirdHighestSalaryFromEmployeeList {
    public static void main(String[] args) {
        System.out.println("-------------------Find Employee who has 3rd highest salary -------------------");
        new ThirdHighestSalaryFromEmployeeList().Employee3rdHighestSalary(new EmployeeData().uniqueEmployeeList());
        System.out.println("#####################################################################################");
    }

    private void Employee3rdHighestSalary(List<Employee> employees) {
        Employee thridHighestSalaryEmployee = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .skip(2).findFirst().get();
        System.out.println("Third Highest salary employee is : "+thridHighestSalaryEmployee);
    }
}
