package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Concatinate {
    public static void main(String [] args)
    {
        List<String> a= Arrays.asList("Charan","How","Are","You");
        Optional<String> b=a.stream().reduce((word1, word2)->word1+"-"+word2);
        b.ifPresent(System.out::println);
    }
}
