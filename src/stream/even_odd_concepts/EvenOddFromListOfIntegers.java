package stream.even_odd_concepts;

import collections_for_stream.ListOfIntegers;

import java.util.stream.Collectors;

public class EvenOddFromListOfIntegers {
    public static void main(String[] args) {
        ListOfIntegers.integerListForEvenOdd()
                .stream()
                .collect(Collectors.partitioningBy(x -> isEven((int) x), Collectors.toList()))
                .forEach((key, value) -> System.out.println((key ? "Even" : "Odd") + " " + value));
    }

    public static boolean isEven(Integer num) {
        return num % 2 == 0;
    }
}
