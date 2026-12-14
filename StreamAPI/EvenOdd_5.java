package StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//Partition a list into even and odd
public class EvenOdd_5 {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1,2,3,4,5);

         Map<Boolean, List<Integer>> result = list.stream()
                    .collect(Collectors.partitioningBy(n->n%2==0));

        System.out.println(result);
    }
}
