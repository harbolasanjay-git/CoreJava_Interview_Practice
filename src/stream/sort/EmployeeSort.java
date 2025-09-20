package stream.sort;

import models.Employee;
import test_data.EmployeeData;

import java.util.Comparator;
import java.util.List;

public class EmployeeSort {
    public static void main(String[] args) {
        System.out.println("-------------------Sort Employee by Age--------------------");
        new EmployeeSort().sortEmployeeByAge(new EmployeeData().uniqueEmployeeList());
        System.out.println("############################################################");

        System.out.println("-------------------Sort Employee by Age in descending order--------------------");
        new EmployeeSort().sortEmployeeByAgeDescending(new EmployeeData().uniqueEmployeeList());
        System.out.println("############################################################");

        System.out.println("-------------------Sort Employee by Age If Same than name--------------------");
        new EmployeeSort().sortEmployeeByAgeThanName(new EmployeeData().sameAgeSalEmployeeList());
        System.out.println("############################################################");

        System.out.println("-------------------Employee Age greater than 11 and less than 40 -------------------");
        new EmployeeSort().sortEmployeeByAgeComparator(new EmployeeData().uniqueEmployeeList());
        System.out.println("#####################################################################################");
    }

    private void sortEmployeeByAge(List<Employee> empList) {
          empList.stream()
                .sorted(Comparator.comparingInt(Employee::getAge))
                 .forEach(System.out::println);
    }

    private void sortEmployeeByAgeDescending(List<Employee> employeeList) {
         employeeList.stream()
                .sorted(Comparator.comparingInt(Employee::getAge).reversed())
                .forEach(System.out::println);
    }

    private void sortEmployeeByAgeThanName(List<Employee> employees) {
        employees.stream()
                .sorted(Comparator.comparingInt(Employee::getAge).thenComparing(Employee::getName))
                .forEach(System.out::println);
    }

    private void sortEmployeeByAgeComparator(List<Employee> employees) {
        employees.stream()
                .filter(employee -> employee.getAge()>11 && employee.getAge()<40)
                .forEach(System.out::println);
    }
}
