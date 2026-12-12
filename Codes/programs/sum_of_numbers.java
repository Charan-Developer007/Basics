package programs;

import java.util.Scanner;

public class sum_of_numbers {

    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        long num=sc.nextLong();
        long sum=0;
        while(num!=0)
        {
            sum=sum+num%10;
            num=num/10;
        }

        System.out.println("streams.Sum is"+sum);

    }
}
