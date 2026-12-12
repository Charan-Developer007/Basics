package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Employee
{
    String name;
    int salary;
    Employee(String name,int salary)
    {
        this.name=name;
        this.salary=salary;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public String toString()
    {
        return "streams.Employee [name=" + name + ", salary=" + salary + "]";
    }

}




public class EmployeeFilter
{
    public static void main(String [] args)
    {
        List<Employee> employees=Arrays.asList(
                new Employee("Charan", 50000),
                new Employee("Surya", 40000),
                new Employee("Tony",35000)
        );

        employees.stream()
                .filter(n-> n.salary> 40000)
                .sorted((n1,n2)->Integer.compare(n2.salary, n1.salary))
                .forEach(System.out::println);

        int q=employees.stream()
                .mapToInt(Employee::getSalary)
                .sum();
        System.out.println(q);

        int p=employees.stream().collect(Collectors.summingInt(Employee::getSalary));
        System.out.println(p);
    }

}