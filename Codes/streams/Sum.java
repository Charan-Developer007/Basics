package streams;

import java.util.Arrays;
import java.util.List;

public class Sum {

    public static void main(String [] args)
    {
        List<Integer> a= Arrays.asList(1,2,3,4);
        int sum=a.stream()
                //for even 	.filter(n->n%2==0)
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println(sum);
    }
}
