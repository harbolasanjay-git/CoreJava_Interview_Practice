package stream.stream_on_integers;

import collections_for_stream.ListOfIntegers;

public class PrintNumbersDivisibleBy5 {
    public static void main(String[] args) {
        ListOfIntegers.integerListWithDuplicates()
                .stream()
                .filter(x->x%5 ==0)
                .distinct()
                .forEach(System.out::println);
    }
}
