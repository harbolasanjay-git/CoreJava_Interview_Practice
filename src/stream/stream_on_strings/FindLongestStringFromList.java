package stream.stream_on_strings;

import collections_for_stream.ListOfStrings;

import java.util.Comparator;
import java.util.List;

public class FindLongestStringFromList {
    public static void main(String[] args) {
        System.out.println("List of Strings : "+ListOfStrings.listOfFruits());
        new FindLongestStringFromList().findLongestString(ListOfStrings.listOfFruits());
    }

    private void findLongestString(List<String> strings) {
        System.out.println("Longest String is : "+strings.stream()
                .max(Comparator.comparingInt(String::length))
                .get());
    }
}
