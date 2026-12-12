package streams;

import java.util.Arrays;
import java.util.List;

public class Count_Empty_Strings {
    public static void main(String[] args) {
        List<String> l= Arrays.asList("Apple","","Bannana","");
        long h=l.stream()
                .filter(n->n.isEmpty())
                //.filter(String::isEmpty)
                .count();
        System.out.println(h);

    }
}
