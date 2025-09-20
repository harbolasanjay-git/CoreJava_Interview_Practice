package stream.convert;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ConvertListToMap {
    public static void main(String[] args) {
        List<String> stringList = Arrays.asList("Apple","Cherry","Mango","Papaya","Banana");
        stringList.stream()
                .collect(Collectors.toMap(k->k,String::length))
                .forEach((key,value)->System.out.println(key+" "+value));

        System.out.println(Stream.of(1, 2, 3, 4, 5, 6)
                .collect(Collectors.filtering(x -> x % 2 == 0, Collectors.counting())));

    }
}
