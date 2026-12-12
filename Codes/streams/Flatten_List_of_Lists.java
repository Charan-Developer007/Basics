package streams;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class Flatten_List_of_Lists {
    public static void main(String[] args) {
        List<List<String>> l=Arrays.asList(Arrays.asList("a","b"), Arrays.asList("c","d"));
        var p=l.stream()
                .flatMap(Collection::stream)
                .toList();
        System.out.println(p);
    }

}


