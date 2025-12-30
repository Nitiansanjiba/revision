package matrix;

import java.util.Arrays;

public class rowcol {
    public static void main(String[] args){

        int[][] arr={{1,2,3,4,5,6,7},
                {20,21,22,23,24,25},
                {31,32,35,36,37,38},
                {42,43,45,46,48,48}};
        int target=43;
        System.out.println(Arrays.toString(matrix(arr, target)) );

    }

    static int[] matrix(int[][] arr,int target){
        int r=0;
        int c=arr.length-1;
        while(r<arr.length && c>0){
            if(arr[r][c]==target){
                return new int[]{r,c};
            }
            if(arr[r][c]<target){
                r++;
            }
            else{
                c--;
            }
        }
        return new int[]{-1,-1};

    }
}
