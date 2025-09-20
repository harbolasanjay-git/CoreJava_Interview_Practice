package stream.stream_on_characters;

import collections_for_stream.ListOfCharacters;

import java.util.Arrays;
import java.util.stream.Stream;

public class RemoveDuplicateChars {
    public static void main(String[] args) {
        System.out.println(ListOfCharacters.getChars());
        Arrays.toString(ListOfCharacters.getChars())
                .chars()
                .mapToObj(c->(char) c)
                .distinct()
                .sorted()
                .forEach(System.out::print);
    }
}
