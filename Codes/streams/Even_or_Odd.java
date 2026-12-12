package streams;

import java.util.Arrays;
import java.util.List;

public class Even_or_Odd {
    public static void main(String [] args)
    {
        List<Integer> s= Arrays.asList(1,2,3,4,5,6,7,8);
        List<Integer> a=s.stream()
                .filter(n->n%2==0)
                .toList();
        System.out.println(a);

        s.stream()
                .filter(n->n%2==0)
                .toList()
                .forEach(System.out::println);
    }
}
