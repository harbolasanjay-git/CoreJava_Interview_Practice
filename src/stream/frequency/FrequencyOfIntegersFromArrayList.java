package stream.frequency;

import collections_for_stream.ListOfIntegers;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyOfIntegersFromArrayList {
    public static void main(String[] args) {
        List<Integer> integerList = ListOfIntegers.integerListWithDuplicates();
        integerList.stream()
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .forEach((k,v) -> System.out.println(k +" -> "+v));
    }
}
