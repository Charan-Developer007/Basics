package streams;

import java.util.Arrays;
import java.util.List;

public class Remove_Empty_Strings {
    public static void main(String[] args) {
        List<String> l= Arrays.asList("Apple","","Bannana","");
        var h=l.stream()
                .filter(n->!n.isBlank())
                .toList();
        System.out.println(h);
    }
}
