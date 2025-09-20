package test_data;

import java.util.function.Function;
import java.util.stream.Collectors;

public class CharacterCountInString {
    public static void main(String arg[]) {
        String str = "Java programming language";
        str.chars()
                .mapToObj(ch->(char) ch)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet()
                .forEach(ent->System.out.println(ent.getKey() + " " +ent.getValue()));
    }
}
