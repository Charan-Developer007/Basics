package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class String_Length {
    public static void main(String [] args)
    {
        List<String> fruits= Arrays.asList("apple","banana","oranges");
        Map<Integer,List<String>> words=fruits
                .stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println(words);
    }
}
