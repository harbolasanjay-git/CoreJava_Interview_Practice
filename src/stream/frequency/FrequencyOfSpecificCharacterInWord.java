package stream.frequency;

import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyOfSpecificCharacterInWord {
    public static void main(String[] args) {
        String str = "Java";
        str.chars()
                .mapToObj(c -> (char) c)
                .filter(c -> c == 'a')
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .forEach((key, value) -> System.out.println("Occurance of " + key + " is : " + value));
    }
}
