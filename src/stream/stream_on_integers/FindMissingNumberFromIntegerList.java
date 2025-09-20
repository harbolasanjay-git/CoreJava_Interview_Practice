package stream.stream_on_integers;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FindMissingNumberFromIntegerList {
    public static void main(String[] args) {
        List<Integer> integerList = List.of(3,1,2,5,3);
        int max = 5;
        List<Integer> uniqueList = integerList.stream().distinct().collect(Collectors.toList());

        int expectedOutput = IntStream.rangeClosed(1,max).sum();

        int actualSum = uniqueList.stream().mapToInt(Integer::intValue).sum();

        int missingNumber =  expectedOutput - actualSum;

        System.out.println("Missing number is :"+missingNumber);

//to Find duplicate number
        integerList.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .forEach((key, value) -> {
                    if (value > 1) {
                        System.out.println(key + " is duplicate.");
                    }
                });
    }
}
