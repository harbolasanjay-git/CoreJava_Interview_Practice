package stream.stream_on_strings;

import collections_for_stream.ListOfStrings;

import java.util.List;
import java.util.stream.Collectors;

public class StringWithPrefixAndSuffix {
    public static void main(String[] args) {
        String collect = ListOfStrings.listOfFruits()
                .stream()
                .collect(Collectors.joining(",", "[", "]"));
        System.out.println(collect);

    }
}
