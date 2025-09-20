import java.util.*;

class Employee {
    String name;
    int age;

    Employee(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public String getName(){
        return name;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}

public class SortEmployee {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", 50),
                new Employee("Bob", 30),
                new Employee("Charlie", 35),
                new Employee("David", 40),
                new Employee("Eve", 30),
                new Employee("Frank", 25),
                new Employee("Grace", 40)
        );

        employees.stream()
                .sorted(Comparator.comparing(Employee::getName).reversed())
                .forEach(System.out::println);

        //Optional<Integer> thirdHighestAge = findThirdHighestAge(employees);
        //thirdHighestAge.ifPresent(age -> System.out.println("Third highest age: " + age));
    }

    public static Optional<Integer> findThirdHighestAge(List<Employee> employees) {
        // Min-Heap of fixed size 3
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        // Use a HashSet to avoid duplicates
        Set<Integer> uniqueAges = new HashSet<>();

        for (Employee emp : employees) {
            int age = emp.getAge();
            if (uniqueAges.add(age)) { // Add only if unique
                minHeap.offer(age);
                if (minHeap.size() > 3) {
                    minHeap.poll(); // Remove smallest element if size > 3
                }
            }
        }

        // If less than 3 unique ages exist, return empty
        return minHeap.size() == 3 ? Optional.of(minHeap.peek()) : Optional.empty();
    }
}

