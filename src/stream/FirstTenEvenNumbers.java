package stream;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class FirstTenEvenNumbers {
    public static void main(String[] args) {
        /*List<Integer> collect = IntStream.iterate(1, i -> i + 1)
                .filter(x -> x % 2 == 0)
                .limit(10)
                .boxed()
                .collect(Collectors.toList());
        for(Integer i: collect){
            System.out.println(i);
        }*/


        /*str.chars()
                .mapToObj(s->(char) s)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet()
                .forEach(k -> System.out.print(k.getKey()+""+k.getValue()));*/
        String str ="aaaabbbccaaccgggg";
        int count = 1;
        for(int i=0;i<str.length()-1;i++){
            //for (int j =1; j<str.length()-1;j++){
                if (str.charAt(i)==str.charAt(i+1)){
                    count ++;
                } else if((str.charAt(i)!=str.charAt(i+1)) || (i==(str.length()-1))){
                    System.out.print(str.charAt(i) +""+ count);
                    count = 1;
                }
            //}
        }

    }
}
