package stream.maths_operation;

import java.util.Arrays;

public class FindSumOrAverage {
    public static void main(String[] args) {
    int[] a = {2, 5, 4, 7, 9};
    //calculating Sum
        System.out.println(Arrays.stream(a)
                .sum());
    //Calculating Average
        System.out.println(Arrays.stream(a)
                .average().getAsDouble());
    }
}
