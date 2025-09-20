package stream.maths_operation;

import models.Employee;
import test_data.EmployeeData;

import java.util.List;

public class MathOperationOnEmployee {
    public static void main(String[] args) {
        List<Employee> employees = new EmployeeData().uniqueEmployeeList();

        System.out.println("-------------------Sum of all Employees Salary--------------------");
        new MathOperationOnEmployee().sumOfAllEmployeesSalary(new EmployeeData().uniqueEmployeeList());
        System.out.println("############################################################");
    }

    private void sumOfAllEmployeesSalary(List<Employee> employees) {
        System.out.println("Round Value : " +Math.ceil(employees.stream()
                .mapToDouble(Employee::getSalary)
                .sum()));

        System.out.println("Decimal two places : " +String.format("%.2f",employees.stream()
                .mapToDouble(Employee::getSalary)
                .sum()));
    }
}
