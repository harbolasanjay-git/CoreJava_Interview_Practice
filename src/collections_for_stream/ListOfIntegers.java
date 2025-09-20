package collections_for_stream;

import java.util.Arrays;
import java.util.List;

public class ListOfIntegers {
    public static List<Integer> integerList(){
        return Arrays.asList(2,4,6,7,9,13,15,17,21,23,34,47);
    }

    public static List<Integer> integerListWithDuplicates(){
        return Arrays.asList(2,4,4,5,5,6,7,9,9,13,15,17,17,21,23,34,47,55,55);
    }

    public static List<Integer> integerListForEvenOdd(){
        return List.of(71, 18, 42, 21, 67, 32, 95, 14, 56, 87);
    }
}
