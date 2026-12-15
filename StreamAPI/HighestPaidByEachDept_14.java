package StreamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

//Find the highest paid employee in each department 
public class HighestPaidByEachDept_14 {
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


        Map<String, Optional<Employee>> result = employees.stream()
                    .collect(Collectors.groupingBy(emp -> emp.getDepartment(), Collectors.maxBy(Comparator.comparingInt(emp -> emp.getSalary()))));

        System.out.println(result);

    }

    // {
    //     Finance=Optional[Employee [name=Esha, department=Finance, salary=60000 ]], 
    //     HR=Optional[Employee [name=Tina, department=HR, salary=45000 ]], 
    //     IT=Optional[Employee [name=Sachit, department=IT, salary=80000 ]], 
    //     Marketing=Optional[Employee [name=Sumit, department=Marketing, salary=52000 ]]}

    
}
