import java.util.Arrays;
import java.util.Scanner;

public class larger {
    public static void main(String[] args){
      int ans=sum(24,90);
        System.out.println("sum of the two number is:"+ans);
        int[] arr={12,56,78,45};
        change(arr);
        System.out.println(Arrays.toString(arr));



    }
    static int sum(int a,int b){
         int sum=a+b;
         return sum;
    }
    static void change(int[] nums){
        nums[0]=23;

    }


}
