package MinorCodes;

import java.sql.SQLOutput;
import java.util.Scanner;


public class SwapInputs {

    public static void main(String[] args) {
       Swaping();
    }

    static void  Swaping(){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the first object to Swap:");
        int inp1 = input.nextInt();

        System.out.println("Enter the second object to Swap:");
        int inp2 = input.nextInt();

        Swap(inp1,inp2);
    }

    static  void Swap(int x,int y){
        System.out.println("x = "+x+" y = "+y);
        int temp;
        temp=x;
        x=y;
        y=temp;
        System.out.println("x = "+x+" y = "+y);

    }

}
