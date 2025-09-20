package string.sort;

import collections_for_stream.ListOfStrings;

import java.util.Comparator;
import java.util.List;

public class SortStringByLength {
    public static void main(String[] args) {
        List<String> listOfStrings = ListOfStrings.listOfFruits();
        listOfStrings.stream()
                .sorted(Comparator.comparingInt(String::length).thenComparing(Comparator.comparing(s->s.toString())))
                .forEach(System.out::println);
    }
}
