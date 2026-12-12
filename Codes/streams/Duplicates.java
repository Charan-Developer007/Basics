package streams;

import java.util.Arrays;
import java.util.List;

public class Duplicates {
    public static void main(String [] args)
    {
        List<Integer> a= Arrays.asList(1,1,2,2,3,3,4,4,5,5);
        List<Integer> b=a.stream()
                .distinct()
                .toList();
        System.out.println(b);
    }
}
