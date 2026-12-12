package streams;

import java.util.Arrays;
import java.util.List;

public class Double_Numbers {

    public static void main(String [] args)
    {
        List<Integer> l= Arrays.asList(1,2,3,4,5,6);
        Integer p=l.stream()
                .filter(n->n%4==0)
                .map(n->n*2)
                .findFirst()
                .orElse(null);
        System.out.println(p);
    }
}
