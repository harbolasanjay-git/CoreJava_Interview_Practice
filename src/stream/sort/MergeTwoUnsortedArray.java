package stream.sort;

import java.util.Arrays;
import java.util.stream.IntStream;

public class MergeTwoUnsortedArray {


    public static void main(String[] args) {
        int a[] = {5,2,98,45,23,23,12,7};
        int b[] = {8,45,34,25,76,78,19};
        System.out.println("Way 1..............");
        IntStream.concat(IntStream.of(a),IntStream.of(b))
                .sorted()
                .forEach(System.out::println);
        System.out.println("Way 2..............");
        IntStream.concat(Arrays.stream(a),Arrays.stream(b))
                .sorted()
                .forEach(System.out::println);
    }
}
