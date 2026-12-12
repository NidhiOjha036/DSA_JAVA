package StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//Find the 2nd and 3rd elements:
public class SecThirdEle_3 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10,20,30,40,30);

        List<Integer> result = list.stream()
                        .skip(1)
                        .limit(2)
                        .collect(Collectors.toList());
        
        System.out.println(result);
    }
}
