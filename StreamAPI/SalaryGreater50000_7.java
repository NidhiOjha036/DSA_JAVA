package StreamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

//Find the first employee with salary > 50,000
public class SalaryGreater50000_7 {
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

        Optional<Employee> result = employees.stream()
                    .filter(emp -> emp.getSalary()>50000)
                    .findFirst();

        if(result.isPresent())
        {
            System.out.println(result.get());
        }
    }
}

class Employee{

    String name;
    String department;
    int salary;

    
    public Employee(String name, String department, int salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public int getSalary() {
        return salary;
    }
    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee [name=" + name + ", department=" + department + ", salary=" + salary+" ]";
    }


    


}
