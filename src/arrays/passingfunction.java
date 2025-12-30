package arrays;

import java.util.Arrays;

public class passingfunction {
    public static void main(String[] args){
        int[] nums= {2,4,6,3,58};
        System.out.println(Arrays.toString(nums));
        change(nums);
        System.out.println(Arrays.toString(nums));


    }

    static void change(int[] arr1){
        arr1[0]=28;
    }
}
