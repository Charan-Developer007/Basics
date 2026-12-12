package streams;

import java.util.Arrays;
import java.util.List;

public class Strin_length {
    public static void main(String [] args)
    {
        List<String> a= Arrays.asList("Apple","Bananna","Orange");
        List<String> b=a.stream()
                .map(S -> S + "->" + S.length())
                .toList();
        System.out.println(b);

    }
}
