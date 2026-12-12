package streams;

import java.util.Arrays;
import java.util.List;

public class Max_value {
    public static void main(String [] args)
    {		List<Integer> list= Arrays.asList(1,-2,-4,-5,-10);
        int max=list.stream()
                .max(Integer::compare)
                //.min(Integer::compare)
                .get();
        System.out.println(max);

    }
}
