package streams;

import java.util.Arrays;
import java.util.List;

public class String_modification {

    public static void main(String [] args)
    {
        List<String> names= Arrays.asList("charan","kiran");
        List<String>l=names.stream()
                .filter(name->name.length()>3)
                .map(String::toUpperCase)
                .toList();
        System.out.println(l);
    }
}
