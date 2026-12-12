package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Join_Strings_with_Comma {
    public static void main(String[] args) {
        List<String> a= Arrays.asList("Apple","Bananna","Orange");
        String b=a.stream()
                .collect(Collectors.joining(","));
        System.out.println(b);
    }
}
