package programs;

import java.util.Scanner;

public class Prime_Range {
    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two numbers");
        int first=sc.nextInt();
        int second=sc.nextInt();
        for(int i=first;i<=second;i++)
        {
            if(isprime(i))
            {
                System.out.println(i+" ");
            }
        }

    }

    private static boolean isprime(int number)
    {
        if(number<=1)
        {
            return false;
        }

        for(int i=2;i<number;i++)
            if(number%i==0)
            {
                return false;
            }
        return true;

    }

}
