package collections.map;

import java.util.*;

public class SortMapByValue {
        public static void main(String[] args) {
            Map<Integer,String> map = new HashMap<>();
            map.put(1,"Sanjay");
            map.put(2,"Harshil");
            map.put(4,"Deepak");
            map.put(5,"Aditya");
            map.put(7,"Mandeep");
            map.put(6,"Rakesh");
            map.put(3,"Pawandeep");

            List<Map.Entry<Integer,String>> list = new ArrayList<>(map.entrySet());
            list.sort(Map.Entry.comparingByValue());
            list.forEach(entry-> System.out.println(entry.getKey()+"<-->"+entry.getValue()));
        }
}
