package stream.sort;

import collections_for_stream.ListOfDecimals;

import java.util.Comparator;

public class SortDoubleList {
    public static void main(String[] args) {
        System.out.println("Sort Decimal in ascending order...");
        ListOfDecimals.getDoubleList()
                .stream()
                .sorted()
                .forEach(System.out::println);
        System.out.println("Sort Decimal in descending order...");
        ListOfDecimals.getDoubleList()
                .stream()
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);
    }
}
