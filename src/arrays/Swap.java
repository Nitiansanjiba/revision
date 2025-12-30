package arrays;


import java.util.Arrays;

public class Swap {
    public static void main(String[] args){
        int[] arr={24,5,64,47};
//        swap(arr,2,1);
//        System.out.println(Arrays.toString(arr));
        reverse(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void reverse(int[] arr){
        int start=0;
        int end=arr.length-1;

        while(start<end){
            swap(arr,start,end);
            start++;
            end--;

        }
    }



    static void swap(     int[] arr,int index1,int index2){
        int temp=arr[index1];
         arr[index1]=arr[index2];
        arr[index2]=temp;
    }
}
