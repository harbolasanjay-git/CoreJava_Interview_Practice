package collections.map;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ConvertArrayListToHashMap {
    public static void main(String[] args) {
        List<String> list = List.of(
                "Delhi", "Uttarakhand", "Harayana",
                "Uttar Pradesh", "Odisa", "Maharastra", "Madhya Pradesh"
        );

        Map<Integer, String> tempMap = list.stream()
                .collect(Collectors.toMap(
                        String::length,           // key = string length
                        s -> s,                   // value = the string itself
                        (existing, replacement) -> existing // if collision, keep the existing one
                ));

        Map<String, Integer> resultMap = tempMap.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getValue,    // key = string
                        Map.Entry::getKey       // value = length
                ));

        System.out.println(resultMap);
    }
}
