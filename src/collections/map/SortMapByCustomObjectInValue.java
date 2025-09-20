package collections.map;

import practice.Employee;

import java.util.*;

public class SortMapByCustomObjectInValue {
    public static void main(String[] args) {
        Map<Integer, Employee> map = new HashMap<>();

        map.put(1, new Employee("Sanjay", 37));
        map.put(3, new Employee("Rakesh", 35));
        map.put(5, new Employee("Deepak", 41));
        map.put(4, new Employee("Mandeep", 11));
        map.put(2, new Employee("Ghanshyam", 44));
        map.put(7, new Employee("Deepak", 37));
        map.put(6, new Employee("Harshil", 6));

        List<Map.Entry<Integer,Employee>> empList = new ArrayList<>(map.entrySet());

        empList.sort(Map.Entry.comparingByValue(Comparator.comparing(Employee::getName).thenComparing(Employee::getAge)));

        empList.forEach(entry-> System.out.println(entry.getKey()+"<-->"+entry.getValue()));
    }
}