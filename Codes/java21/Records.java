package java21;

record Person(String name,int age) {}
record Employee(String job,int salary) {}

public class Records {
    public static void main(String [] args)
    {

        Person P=new Person("Charan",21);
        Employee E=new Employee("Software Engineeer",50000);
        System.out.println(P.name());
        System.out.println(E.job());
    }
}
