package streams;

import java.util.Arrays;
import java.util.List;

public class Limit_to_First_3_Numbers {
    public static void main(String[] args) {
        var l= Arrays.asList(1,2,3,4);
        List<Integer> p=l.stream()
                .limit(3)
                .toList();
        System.out.println(p);
    }
}
