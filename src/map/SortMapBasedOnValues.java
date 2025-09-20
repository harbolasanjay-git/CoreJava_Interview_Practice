package map;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class SortMapBasedOnValues {

        public static void main(String[] args) {
        Map<Integer,String> map = new HashMap<>();
        map.put(1,"Sanjay");
        map.put(2,"Rakesh");
        map.put(3,"Harshil");
        map.put(4,"Mandeep");
        map.put(5,"Pawandeep");
        map.put(6,"Aditya");

        // Sort map based on Value

        map.keySet().stream()
                .sorted(Comparator.comparing(map::get))
                .forEach(x->System.out.println(map.get(x)));
    }

}
