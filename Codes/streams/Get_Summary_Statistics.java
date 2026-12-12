package streams;

import java.util.Arrays;

public class Get_Summary_Statistics {
    public static void main(String[] args) {
        var l = Arrays.asList(1, 2, 3, 4, 5);
        var stat = l.stream()
                .mapToInt(Integer::intValue)
                .summaryStatistics();
        System.out.println(stat);
    }
}
