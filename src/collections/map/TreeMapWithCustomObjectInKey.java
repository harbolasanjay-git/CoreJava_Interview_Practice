package collections.map;

import java.util.TreeMap;

public class TreeMapWithCustomObjectInKey {
    public static void main(String[] args) {
        TreeMap<Person,String> persons = new TreeMap<>(
                (Person p1,Person p2)-> {
                    int comp = p1.name.compareTo(p2.name);
                    if(comp ==0){
                        comp =  Integer.compare(p1.getAge(),p2.getAge());
                    }
                    return comp;
                });
        // Add some Person objects
        persons.put(new Person("Alice", 30), "Developer");
        persons.put(new Person("Bob", 25), "Designer");
        persons.put(new Person("Charlie", 35), "Manager");
        persons.put(new Person("Bob", 40), "Designer");
        persons.put(new Person("Alice", 18), "Developer");
        persons.forEach((key,value)->System.out.println(key+ " "+value));
    }
}
