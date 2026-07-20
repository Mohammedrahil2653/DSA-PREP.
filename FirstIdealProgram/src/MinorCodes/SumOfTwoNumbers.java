package MinorCodes;

import java.util.Scanner;

public class SumOfTwoNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("The Sum of :");
        int num1 = input.nextInt();
        System.out.println("+");
        int num2 = input.nextInt();

        int Sum = num1+num2;
        System.out.print("="+ Sum);
    }
}
