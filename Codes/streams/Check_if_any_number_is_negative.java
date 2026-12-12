package streams;

import java.util.Arrays;

public class Check_if_any_number_is_negative {
    void main()
    {
        var l= Arrays.asList(1,-1,2,-3,4);
        var p=l.stream()
                //.filter(n->n<0)
                //.toList();
                .anyMatch(n->n<0);
        System.out.println(p);
    }

}
