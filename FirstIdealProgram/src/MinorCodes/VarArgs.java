package MinorCodes;

import java.lang.reflect.Array;
import java.lang.reflect.Type;

public class VarArgs {

    static void Array(int x[]){
        System.out.println("Array length is :"+ x.length);

        for(int i=0;i<x.length;i++){
            System.out.println(x[i]+" ");
        }
    }

    public static void main(String[] args) {
        int x[] ={0, 1,4,1,3,32,34,35,1234,};
        int y[] = {22,44,234,55};
        Array(x);
        Array(y);
    }
}
