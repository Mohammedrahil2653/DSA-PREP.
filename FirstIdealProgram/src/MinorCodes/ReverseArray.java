package MinorCodes;

class ReverseArray<T> {
    T[] a;

    ReverseArray(T[] a){
        this.a = a;
    }

    T GetData(int i){
        return a[i];
    }


    static void PrintArray(T b) {
        for (int i = 0; i < b.length(); i++) {
            System.out.println(b.getData);
        }
    }

   static void ReverseInt(int[] a) {
        int j = a.length;
        for (int i = 0; i < j; i++) {
            int temp;
            temp = a[i];
            a[i] = a[j];
            a[j] = temp;
            j--;
            System.out.println(a[j]);
        }
    }
    public static void  main(String[] args) {
        int a[]= {12, 33, 2, 53, 2};

        PrintArray(a);
        ReverseInt(a);
        PrintArray(a);
    }

}