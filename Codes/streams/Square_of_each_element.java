package streams;

import java.util.Arrays;

public class Square_of_each_element {
    public static void main(String[] args)
    {

//		The var identifier, introduced in Java 10, allows the compiler
//		to automatically determine the type of a local variable
//		from its initializer, a feature known as local-variable type inference.
//		This helps reduce boilerplate code and improve readability.
        var l= Arrays.asList(1,2,3,4,5,6,7);
        var p=l.stream()
                .map(n->n*n)
                .toList();
        System.out.println(p);
    }
}
