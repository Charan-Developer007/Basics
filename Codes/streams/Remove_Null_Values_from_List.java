package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class Remove_Null_Values_from_List {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("a", null, "b", null, "c");
        var p=list.stream()
                .filter(Objects::nonNull)
                .toList();
        System.out.println(p);
    }
}
