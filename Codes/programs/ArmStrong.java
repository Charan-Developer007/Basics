package programs;

import java.util.Scanner;

public class ArmStrong {
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int originalNumber = sc.nextInt();
        int temp = originalNumber;
        int n = 0;
        int result = 0;
        while (temp != 0) {
            temp = temp / 10;
            n++;
        }
        temp = originalNumber;
        while (temp != 0) {
            int digit = temp % 10;
            result = (int) (result + Math.pow(digit, n));
            temp = temp / 10;
        }
        if (result == originalNumber) {
            System.out.println("Armstrong");
        } else {
            System.out.println("Not Armstrong");
        }
    }
}
