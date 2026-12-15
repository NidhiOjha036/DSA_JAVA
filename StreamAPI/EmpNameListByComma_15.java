package StreamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//Convert a list of employee names into a comma-separated string 
public class EmpNameListByComma_15 {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>(Arrays.asList(
            new Employee("Abhishek", "IT", 50000),
            new Employee("Ankit", "IT", 70000),
            new Employee("Rahul", "HR", 40000),
            new Employee("Tina", "HR", 45000),
            new Employee("Esha", "Finance", 60000),
            new Employee("Naman", "Finance", 55000),
            new Employee("Sachit", "IT", 80000),
            new Employee("Pushp", "Marketing", 50000),
            new Employee("Sumit", "Marketing", 52000)
        ));

        String result = employees.stream()
                    .map(emp -> emp.getName())
                    .collect(Collectors.joining(","));

        System.out.println(result);
    }

    // output - Abhishek,Ankit,Rahul,Tina,Esha,Naman,Sachit,Pushp,Sumit
}
