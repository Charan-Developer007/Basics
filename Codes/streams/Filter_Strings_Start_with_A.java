package streams;

import java.util.Arrays;
import java.util.List;

public class Filter_Strings_Start_with_A {public static void main(String[] args) {
    List<String> list = Arrays.asList("Apple", "Banana", "Avocado");
    list.stream()
            .filter(s->s.startsWith("A"))
            //.filter(s->s.endsWith("a"))
            .forEach(System.out::println);
}

}
