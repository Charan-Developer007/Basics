package programs;

import java.util.Scanner;

public class Palindrome_Number {

    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int number=sc.nextInt();
        int temp=number;
        int rem=0;
        int reverse=0;
        while(temp!=0)
        {
            rem=temp%10;
            reverse=reverse*10+rem;
            temp=temp/10;
        }
        if(number==reverse)
        {
            System.out.println("Palindrome");
        }
        else
        {
            System.out.println("Not Palindrome");
        }
    }

}
