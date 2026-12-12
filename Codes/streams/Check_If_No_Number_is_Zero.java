package streams;

import java.util.Arrays;

public class Check_If_No_Number_is_Zero {
    public static void main(String [] args)
    {
        var l= Arrays.asList(1,2,4);
        var p=l.stream()
                .noneMatch(n->n==0);
        System.out.println(p);
    }
}
