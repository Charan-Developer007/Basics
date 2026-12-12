package streams;

import java.util.Arrays;
import java.util.List;

public class Sort_Integers {
    public static void main(String[] args)
    {
        List<Integer> a = Arrays.asList(1, 100, 9, 8);
        List<Integer> b=a.stream()
                .sorted()
                //.sorted(Comparator.reverseOrder())
                .toList();
        System.out.println(b);

    }
}
