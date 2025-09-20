package practice;

import java.util.Comparator;
import java.util.List;

public class StreamAndEmployee {
    public static void main(String[] args) {
        List<Employee> employeeList = List.of(
          new Employee("Sanjay",37),
                new Employee("Rakesh",35),
                new Employee("Deepak",41),
                new Employee("Mandeep",11),
                new Employee("Ghanshyam",44),
                new Employee("Deepak",37),
                new Employee("Harshil",6)
        );

        employeeList.stream()
                .sorted(Comparator.comparing(Employee::getName).thenComparingInt(Employee::getAge))
                .forEach(System.out::println);
    }
}
