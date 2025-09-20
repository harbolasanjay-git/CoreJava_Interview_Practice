package collections.map;

import org.w3c.dom.ls.LSOutput;

import java.util.*;

public class IterateMapByStream {
    public static void main(String[] args) {
        Map<Integer,String> map = new HashMap<>();
        map.put(1,"Sanjay");
        map.put(2,"Harshil");
        map.put(4,"Deepak");
        map.put(5,"Aditya");
        map.put(7,"Mandeep");
        map.put(6,"Rakesh");
        map.put(3,"Pawandeep");

        Map<Integer,String> sortedMap = new TreeMap<>();
        sortedMap.putAll(map);

        map.entrySet()
                .forEach(set-> System.out.println(set.getKey() + "<-->"+set.getValue()));

        System.out.println("Sorted Map");
        sortedMap.entrySet().forEach((entrySet-> System.out.println(entrySet.getKey()+"<-->"+entrySet.getValue())));
    }
}
