package stream.sort;

import java.util.Comparator;
import java.util.List;

public class SortStringByLength {
    public static void main(String[] args) {
        List<String> los = List.of("Sanjay", "Mandeep", "Harshil", "Pawandeep", "Ghanshyam");
        //Normal Comparing
        los.stream()
                .sorted(Comparator.comparing(String::length))
                .forEach(System.out::println);
        //Comparing when two string with same length and compare with name
        System.out.println("----------------");
        los.stream()
                .sorted(Comparator.comparing(String::length).thenComparing(String::compareTo))
                .forEach(System.out::println);
    }
}
