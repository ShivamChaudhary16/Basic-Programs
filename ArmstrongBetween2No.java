//This is a program to check Armstrong numbers between between 2 given inputs

import java.util.Scanner;

public class ArmstrongBetween2No {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter the first number");
        int n1 = in.nextInt();

        System.out.println("Enter the second number");
        int n2 = in.nextInt();

        for ( ; n1 <= n2; n1++) {
            int original = n1;
            int temp = original;
            int rem = 0;
            double answer = 0;
            int digit = 0;
            while (temp > 0) {
                temp = temp / 10;
                digit++;
            }
            temp = original;
            while (temp > 0) {
                rem = temp % 10;
                temp = temp / 10;
                answer = answer + Math.pow(rem, digit);
            }
            if (answer == original) {
                System.out.println((int)(answer) +"  is an Armstrong number");
            }

        }
    }
}
