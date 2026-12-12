package streams;

import java.util.Arrays;
import java.util.List;

public class Triple_even_numbers {

    public static void main(String[]args)
    {
        List<Integer> l= Arrays.asList(1,2,2,4,5);
        int p=l.stream()
                .filter(n->n%3==0)
                .map(n->n*3)
                .findAny()
                .orElse(0); //use 0 for primitive datatype or null for Integer object
        System.out.println(p);
    }
}
