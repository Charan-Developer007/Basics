package streams;

import java.util.Arrays;
import java.util.List;

public class Integer_to_String {
    public static void main(String [] args)
    {
        List<Integer> l= Arrays.asList(1,2,3,4,5);
        List<String>p=l.stream()
                .map(String::valueOf)
                .filter(s->s instanceof String)
                .toList();
        System.out.println(p);

    }
}
