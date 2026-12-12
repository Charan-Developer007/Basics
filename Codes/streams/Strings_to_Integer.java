package streams;

import java.util.Arrays;
import java.util.List;

public class Strings_to_Integer {
    public static void main(String[] args) {
        List<String> l= Arrays.asList("10","20");
        List<Integer> p=l.stream()
                .map(Integer::valueOf)
                //.map(String::valueOf)
                .filter(s->s instanceof Integer)
                .toList();
        System.out.println(p);

    }
}
