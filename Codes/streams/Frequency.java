package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Frequency {
    public static void main(String[] args)
    {
        List<String> items= Arrays.asList("apple", "banana", "apple", "orange", "banana");
        Map<String,Long> frequency=items
                .stream()
                .collect(Collectors.groupingBy(e->e, Collectors.counting()));
        System.out.println(frequency);
    }
}
