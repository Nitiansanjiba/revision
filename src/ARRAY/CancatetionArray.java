package ARRAY;

import java.util.Arrays;

public class CancatetionArray {
    public static void main(String[] args){
        int[] num={2,1};
        int[] result=Copy(num);
        System.out.println(Arrays.toString(result));
//        for (int i = 0; i <num.length+1 ; i++) {
//            System.out.println(Arrays.toString(result));
//
//        }

    }
    public static int[] Copy(int[] arr){
        int n=arr.length;
        int[] copyarr=new int[2*n];
        for (int i = 0; i <n ; i++) {
            copyarr[i]=arr[i];
            copyarr[i+n]=arr[i];

        }
        return copyarr;
    }
}
