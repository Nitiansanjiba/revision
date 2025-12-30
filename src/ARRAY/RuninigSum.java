package ARRAY;

import java.util.Arrays;

public class RuninigSum {
    public static void main(String[] args){
        int[] arr={3,14,6,7,10,0,12};
        int result1=TotalSum(arr);
        System.out.println("total sum is :"+result1);
        int[] result=Sum(arr);
        System.out.println(" the sum of running :"+ Arrays.toString(result));

    }
    public static int[] Sum(int[] arr){

        for (int i = 1; i <arr.length; i++) {
            arr[i]=arr[i]+arr[i-1];

        }
        return arr;
    }
    public static int TotalSum(int[] arr){
        int sum=0;
        for (int i = 0; i < arr.length; i++) {
            sum+=arr[i];


        }
        return sum;

    }
}
