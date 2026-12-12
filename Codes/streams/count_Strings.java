package streams;

import java.util.Arrays;
import java.util.List;

public class count_Strings {
    public static void main(String[] args)
    {
//		List<String> list=Arrays.asList("Charan","Kiran","hi");
//		List<String> count=list
//				.stream()
//				.filter(name->name.length()>3)
//				.toList();


        // Count Strings with Length Greater Than 3
        List<String> list= Arrays.asList("Charan","Kiran","hi");
        long a=list.stream()
                .filter(name->name.length()>3)
                .count();
        System.out.println(a);

    }
}
