package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Group_Strings_by_Length {
    public static void main(String[] args) {

        List<String> l= Arrays.asList("Apple","","Bannana","");
        Map<Integer,List<String>> p= l.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println(p);
    }
}
