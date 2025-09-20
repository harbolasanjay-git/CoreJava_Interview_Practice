import java.util.*;
import java.util.stream.Collectors;

import static java.lang.Long.sum;

public class TestClass {

    public static void main(String[] args) {
        //Test Case:
        List<int[]> inputs = Arrays.asList(new int[] {1,2}, new int[] {3,4,5}, new int[] {1,2});
        List<int[]> exepectedOutputs = Arrays.asList(new int[] {1,2}, new int[] {3,4,5});

        List<int[]> duplicates = dedup(inputs);
        //System.out.println(duplicates);
        duplicates.forEach(ar->System.out.print(Arrays.toString(ar)));
    }

    public static List<int[]> dedup(List<int[]> inputs) {
        // Remove duplicates from an unsorted list
        List<int[]> listOfItems =
        /*inputs.stream()
                .collect(Collectors.groupingBy(array->Arrays.toString(array),
                        LinkedHashMap::new,Collectors.toList()))
                .values().stream()
                .filter(list->list.size()>1)
                .flatMap(Collection::stream)
                .collect(Collectors.toList());*/

        inputs.stream()
                .collect(Collectors.groupingBy(array->Arrays.hashCode(array),
                        LinkedHashMap::new, Collectors.mapping(ar->ar,Collectors.toList())))
                .values().stream()
                //.filter(ls->ls.size()==1)
                .map(ls->ls.get(0))
                .collect(Collectors.toList());

        return listOfItems;
    }

}

