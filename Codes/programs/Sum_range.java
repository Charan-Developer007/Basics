package programs;

import java.util.Scanner;

public class Sum_range {
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first number");
        int a=sc.nextInt();
        System.out.println("Enter second number");
        int b=sc.nextInt();
        int sum=0;
        for(int i=a;i<=b;i++)
        {
            sum=sum+i;
        }
        System.out.println(sum);
    }
}
