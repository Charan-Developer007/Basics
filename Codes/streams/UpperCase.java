package streams;

import java.util.Arrays;
import java.util.List;

public class UpperCase {

    public static void main(String [] args)
    {
        List<String> a= Arrays.asList("charan","kiran");
        List<String> b=a
                .stream()
                .map(String::toUpperCase)
                .toList();
        System.out.println(b);

    }
}
