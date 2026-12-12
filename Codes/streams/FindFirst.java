package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FindFirst {
    public static void main(String [] args)
    {
        List<String> names= Arrays.asList("Charan","Arup","Surya","Tony");
        Optional<String> result=names
                .stream()
                .filter(n->n.startsWith("c"))
                .findFirst();
        result.ifPresent(System.out::println);

    }
}
