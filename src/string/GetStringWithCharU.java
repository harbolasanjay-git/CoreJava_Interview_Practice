package string;

import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class GetStringWithCharU {
    public static void main(String[] args) {
        String str = "The curious students asked curious questions during the curious lecture, making the atmosphere full of curious energy.";
        Stream.of(str.split(" "))
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet().stream()
                .filter(entry->entry.getKey().contains("u") && entry.getValue()>=2)
                .forEach(System.out::println);
    }
}
