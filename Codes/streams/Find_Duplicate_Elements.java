package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Find_Duplicate_Elements {
    public static void main(String[] args) {
        List<Integer> l= Arrays.asList(1,2,3,3,4,4,5,5,5);

        Set<Integer> p=l.stream()
                .collect(Collectors.toSet());

        System.out.println(p);
    }
}
