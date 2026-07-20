package ScannerInput;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.print("Enter an input value: ");
        Scanner inp = new Scanner(System.in);
        int rollno = inp.nextInt();
        System.out.println("the rollno. number is : "+rollno);

        System.out.print("Enter name :");
        String name = inp.next();
        System.out.println("the name is : "+name);
    }
}