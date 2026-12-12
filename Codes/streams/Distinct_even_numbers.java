package streams;

import java.util.Arrays;
import java.util.List;

public class Distinct_even_numbers {
    public static void main(String[]args)
    {
        List<Integer> l= Arrays.asList(1,2,2,3,3,4,4,5,6);
        List<Integer>p=l.stream()
                .filter(n->n%2==0)
                .distinct()
                .toList();
        System.out.println(p);

    }
}
