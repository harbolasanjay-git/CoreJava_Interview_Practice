package collections_for_stream;

import models.Employee;

import java.util.Comparator;
import java.util.TreeMap;

public class TreeMapWithComparator {
    public static void main(String[] args) {
        TreeMap<Employee,String> employeeTreeMap = new TreeMap<>((Employee e1,Employee e2)-> e2.getAge()-e1.getAge());
        employeeTreeMap.put(new Employee(101,"Rakesh", 35,179000.79),"IT");
        employeeTreeMap.put(new Employee(102,"Harshil", 5,279000.59),"ADMIN");
        employeeTreeMap.put(new Employee(104,"Sanjay", 35,158000.80),"IT");
        employeeTreeMap.put(new Employee(105,"Deepak", 40,158000.90),"ACCOUNT");
        employeeTreeMap.put(new Employee(103,"Mandeep", 11,249000.79),"ADMIN");

        employeeTreeMap.forEach((key,value)-> System.out.println(key + " "+value));
    }
}
