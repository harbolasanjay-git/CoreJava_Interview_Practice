package stream.find_element;

import java.util.HashSet;
import java.util.Set;

public class FindFirstRepeatedCharacterInString {
    public static void main(String[] args) {
        String input = "Java Articles are Awesome";
        Set<Character> characterSet = new HashSet<>();
        Character firstCharacter = input.chars()
                .mapToObj(c->(char) c)
                .filter(c->!characterSet.add(c))
                .findFirst()
                .get();
        System.out.println("First repeated character is : "+firstCharacter);
    }
}
