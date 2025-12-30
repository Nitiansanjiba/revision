package ARRAY;

public class Maxisum {
    public static void main(String[] args){
        int[] arr={3,14,6,7,10,0,12};
        int n=3;
        int result=Sum(arr,n);
        System.out.println(" the maximum sum is :"+ result);

    }
    public static int Sum(int[] arr,int n){
        int curSum=0;
        int MaxSum=0;
        for(int i=0;i<n;i++){
            curSum+=arr[i];
        }
        MaxSum=curSum;
        for (int i = n; i <arr.length ; i++) {
            curSum=curSum+arr[i]-arr[i-n];
            MaxSum=Math.max(MaxSum,curSum);


        }
        return MaxSum;
    }
}
