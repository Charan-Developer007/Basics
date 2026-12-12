package programs;

import java.util.Scanner;

public class Prime {
    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int number=sc.nextInt();
        boolean a=true;
        if(number<=1)
        {
            a=false;
        }
        else
        {
            for(int i=2;i<number;i++)
            {
                if(number%i==0)
                {
                    a=false;
                    break;
                }
            }
        }
        if(a)
        {
            System.out.println(number+" "+"is prime number");
        }
        else
        {
            System.out.println(number+" "+"is not prime number");
        }
    }
}
