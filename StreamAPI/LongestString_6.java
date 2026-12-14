package StreamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

//Find the longest string in a list
public class LongestString_6 {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Java","SpringBoot","API");

          Optional<String> result = list.stream()
                .max(Comparator.comparing(n -> n.length()));
        
        if(result.isPresent())
        {
            System.out.println(result.get());
        }
    }
}
