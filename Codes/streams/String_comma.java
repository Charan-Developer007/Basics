package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class String_comma {
    public static void main(String [] args)
    {
        List<String> l= Arrays.asList("apple","bananna");
        String joined=l.stream()
                .collect(Collectors.joining(","));
        System.out.println(joined);
    }
}
