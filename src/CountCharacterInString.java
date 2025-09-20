import java.util.function.Function;
import java.util.stream.Collectors;

public class CountCharacterInString {
    public static void main(String[] args) {
        String str = "Sanjay Harbola";
        str.chars()
                .mapToObj(c->(char) c)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet()
                .forEach(entry -> System.out.println(entry.getKey()+" "+entry.getValue()));
    }
}
