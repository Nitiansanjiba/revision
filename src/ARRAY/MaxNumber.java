package ARRAY;

public class MaxNumber {
    public static void main(String[] args){
        int[] num={4,1,5,3,13};
        int result=MaxiNumber(num);
        System.out.println("the maximum number is :"+ result);

    }
    public static int MaxiNumber(int[] arr){
        int min=arr[0];
        for (int i = 1; i <arr.length ; i++) {
            if(arr[i]<min){
                min=arr[i];

            }

        }
        return min;
    }
}
