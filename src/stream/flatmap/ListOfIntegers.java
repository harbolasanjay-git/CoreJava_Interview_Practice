package stream.flatmap;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ListOfIntegers {
    public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(1,2,3,4,5);
        List<Integer> list2 = Arrays.asList(6,7,8,9,10);
        List<Integer> list3 = Arrays.asList(11,12,13,14,15);
        List<Integer> list4 = Arrays.asList(16,17,18,19,20);

        List<List<Integer>> intergerList = List.of(list1,list2,list3,list4);

        System.out.println(intergerList.stream()
                .flatMap(List::stream)
                .map(String::valueOf)
                .collect(Collectors.joining(",")));
    }
}
