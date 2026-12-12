package java21;

public class SwitchPattern {
    static String describe(Object obj) {
        return switch (obj) {
            case Integer i -> "Integer: " + i;
            case String s -> "String: " + s;
            case Double d -> "Double:" + d;
            case Boolean b-> "Boolean:"+b;
            case null -> "Null value";
            default -> "Unknown type";
        };
    }

    public static void main(String[] args) {
        System.out.println(describe(10));      // Integer: 10
        System.out.println(describe("Java"));// String: Java
        System.out.println(describe(799899.90));
        System.out.println(describe(true));
    }
}
