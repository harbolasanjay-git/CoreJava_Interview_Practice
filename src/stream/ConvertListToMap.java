package stream;

import java.util.List;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;
public class ConvertListToMap {
    public static void main(String[] args) {
        List<Emp> list = Arrays.asList(
                new Emp(1, "ram"),
                new Emp(1, "rama"),
                new Emp(2, "sita")
        );

        Map<Integer, String> result = list.stream()
                .collect(Collectors.toMap(
                        Emp::getId,
                        Emp::getName,
                        (name1, name2) -> name1.length() >= name2.length() ? name1 : name2
                ));

        System.out.println(result);
    }
}
