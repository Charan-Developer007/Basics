package streams;

import java.util.Arrays;
import java.util.List;

public class Count_Numbers {public static void main(String [] args)
{
    List<Integer> l= Arrays.asList(1,2,3,4,5,6,6,7,8,9,10,11);
    Long p=l.stream()
            .filter(n->n>10)
            .count();
    System.out.println(p);


}
}
