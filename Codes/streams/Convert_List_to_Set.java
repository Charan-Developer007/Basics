package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Convert_List_to_Set {

    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 2, 3, 4);
        Set<Integer> set = list.stream()
                .collect(Collectors.toSet());
        System.out.println(set);
    }
}
