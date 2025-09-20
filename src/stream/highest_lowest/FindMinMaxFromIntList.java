package stream.highest_lowest;

import collections_for_stream.ListOfIntegers;

import java.util.Comparator;
import java.util.Optional;

public class FindMinMaxFromIntList {
    public static void main(String[] args) {
        Optional<Integer> maxNumber = ListOfIntegers.integerList()
                .stream()
                .max(Comparator.naturalOrder());
        System.out.println("max = "+maxNumber.get());
        Optional<Integer> minNumber = ListOfIntegers.integerList()
                .stream()
                .min(Comparator.naturalOrder());
        System.out.println("min = "+minNumber.get());
    }
}
