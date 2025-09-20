package stream.find_element;

import java.util.*;

public class FindDuplicateElement {
    public static void main(String[] args) {
        List<Integer> myList = Arrays.asList(10,15,8,49,25,98,98,32,15);
        Set<Integer> set = new HashSet<>();
        myList.stream()
                .filter(ele -> !set.add(ele))
                .forEach(System.out::println);
    }
}
