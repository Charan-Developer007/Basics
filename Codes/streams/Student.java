package streams;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Student {
    String name;
    double rollno;
    long id;
    Student(String name,double rollno,long id)
    {
        this.name=name;
        this.id=id;
        this.rollno=rollno;
    }
    @Override
    public String toString() {
        return "streams.Student [name=" + name + ", rollno=" + rollno + ", id=" + id + "]";
    }

    public static void main(String [] args)
    {
        List<Student> l=new ArrayList<>();
        l.add(new Student("Charan",123,121));
        l.add(new Student("Arup",233,334));
        l.stream()
                .sorted(Comparator.comparing((Student s)->s.id)
                        .thenComparing(s->s.name))
                //.forEach(s->System.out.println(s.id+s.name));
                .forEach(System.out::println);
    }

}
