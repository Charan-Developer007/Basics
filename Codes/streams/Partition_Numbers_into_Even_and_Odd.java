package streams;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Partition_Numbers_into_Even_and_Odd {
    public static void main(String [] args)
    {
        var l= Arrays.asList(1,2,3,4,5,6,7,8);
        var p=l.stream()
                .collect(Collectors.partitioningBy(n->n%2==0));
        System.out.println(p);

    }

}
