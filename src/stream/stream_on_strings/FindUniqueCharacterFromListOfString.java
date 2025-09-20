package stream.stream_on_strings;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindUniqueCharacterFromListOfString {
    public static void main(String[] args) {
        /*List<String> stringList = List.of("1,8,4,3","2,4,8,5","6,9,7,2");
        //O/P: 1,2,3,4,5,6,7,8,9
        System.out.println(
        stringList.stream()
                .flatMap(s->Arrays.stream(s.split(",")))
                .distinct()
                .sorted()
                .map(String::valueOf)
                .collect(Collectors.joining(","))
        );*/
        String str = "a,b,c,,";
        String[] ary = str.split(",");
// The expected result exceeds 3. However it turns out to be 3.
        System.out.println(ary.length);
        for(int i=0;i<ary.length;i++){
            System.out.println("num = " +ary[i]);
        }
    }
}
