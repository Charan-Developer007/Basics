package programs;

import java.util.Scanner;

public class Palindrome_String {
    public static void main(String [] args)
    {

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String");
        String name=sc.next();
        String reverse="";
        for(int i=name.length()-1;i>=0;i--)
        {
            reverse=reverse+name.charAt(i);
        }
        if(name.equalsIgnoreCase(reverse))
        {
            System.out.println("Palindrome");
        }
        else
        {
            System.out.println("Not palindrome");
        }
    }
}
