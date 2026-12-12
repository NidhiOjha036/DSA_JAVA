package StreamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

//Find the 2nd highest salary
public class SecMaxSalary_4 {
    public static void main(String[] args) {
        
        List<Integer> list = Arrays.asList(20,10,10,45,30,45,5,20);

        //List<Integer> list = Arrays.asList(45,45,45);

        Optional<Integer> result = list.stream()
                        .distinct()
                        .sorted(Comparator.reverseOrder())
                        .skip(1)
                        .findFirst();

        if(result.isPresent())
        {
            System.out.println(result.get());
        }else{
            System.out.println("No second highest Salary");
        }
        
    }
}
