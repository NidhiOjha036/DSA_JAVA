package StreamAPI;
import java.util.*;
import java.util.stream.Collectors;

public class FreqElement_10 {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(3,2,3,4,4,1,2,1,1,1,5,6,5);

        Map<Integer,Long> result = list.stream()
                        .collect(Collectors.groupingBy(ele -> ele, Collectors.counting()));

        System.out.println(result);

    }
}
