package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Sort_String {

    public static void main(String [] args)
    {
        List<String> names= Arrays.
                asList("Charan","Prashant","Arup");

        names.stream()
                .sorted()
                //.sorted(Comparator.reverseOrder())
                //.collect(Collectors.toList())
                .forEach(System.out::println);;

        var a=Arrays.asList(10,9,1,4,5);
        Integer  b=a.stream()
                .sorted(Comparator.reverseOrder())
                .skip(1).findFirst().get();
        System.out.println(b);
    }
}
