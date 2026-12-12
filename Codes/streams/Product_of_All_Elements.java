package streams;

import java.util.Arrays;

public class Product_of_All_Elements {
    public static void main(String [] args)
    {
        var list = Arrays.asList(1, 2, 3, 4);
        var p=list.stream()
                .reduce((a,b)->a*b)
                .get();
        System.out.println(p);
    }
}
