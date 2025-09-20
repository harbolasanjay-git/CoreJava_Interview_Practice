package stream.stream_on_integers;

import collections_for_stream.ListOfIntegers;

import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicatesFromList {
    public static void main(String[] args) {
        new RemoveDuplicatesFromList().removeDuplicates(ListOfIntegers.integerListWithDuplicates());
    }

    private void removeDuplicates(List<Integer> integers) {
        System.out.println("Distinct elements are : "+
                integers.stream()
                .distinct()
                .map(String::valueOf)
                .collect(Collectors.joining(", ")));
    }
}
