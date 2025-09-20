package stream.sort;

import models.dummy.Employee;
import models.dummy.Department;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeSalarySortByDepartment {
    public static void main(String[] args) {
        Department hr = new Department("HR");
        Department it = new Department("IT");
        Department finance = new Department("Finance");

        List<Employee> employees = Arrays.asList(
                new Employee("Alice", hr, 50000),
                new Employee("Bob", hr, 60000),
                new Employee("Alen", hr, 75000),
                new Employee("Charlie", it, 70000),
                new Employee("David", it, 80000),
                new Employee("Steve", it, 95000),
                new Employee("Eve", finance, 90000),
                new Employee("Michael", finance, 100000)
        );

        Map<Department, Employee> highestPaidPerDept = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)),
                                Optional::get
                        )
                ));

Map<Department,Employee> departmentWiseEmployeeSalary = employees.stream()
                        .collect(Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.collectingAndThen(
                                        Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)),
                                        Optional::get
                                                )
                        ));
departmentWiseEmployeeSalary.forEach((dept,emp)-> System.out.println(dept.getName()+" "+emp.getName()+" "+emp.getSalary()));
        highestPaidPerDept.forEach((dept, emp) ->
                System.out.println(dept.getName() + " -> " + emp)
        );
    }
}
