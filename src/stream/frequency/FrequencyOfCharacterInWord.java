package stream.frequency;

import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class FrequencyOfCharacterInWord {
    public static void main(String[] args) {
        String str = "Java concept of the day";
        new FrequencyOfCharacterInWord().getFrequencyOfCharacterInWord(str);

        str.chars()
                .mapToObj(c->(char)c)
                .filter(c->c!=' ')
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet()
                .forEach(c->System.out.print(c.getKey()+"->"+c.getValue()));
    }

    private void getFrequencyOfCharacterInWord(String str) {
        str.chars()
                .mapToObj(c->(char) c)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet()
                .forEach(ent-> System.out.println(ent.getKey() + " "+ent.getValue()));
    }
}
