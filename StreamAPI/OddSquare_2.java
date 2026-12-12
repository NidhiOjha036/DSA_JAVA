package StreamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import java.util.stream.Collectors;

//Filter odd numbers & square them:
public class OddSquare_2 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,5));

        List<Integer> result = list.stream()
                        .filter(n -> n%2==1)
                        .map(n -> n*n)
                        .collect(Collectors.toList());

        System.err.println(result);
    }
}
