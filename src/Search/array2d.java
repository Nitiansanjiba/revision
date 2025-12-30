package Search;

import java.util.Arrays;

public class array2d {

    public static void main(String[] args){
        int[][] arr={
                {12,23,24,25},
                {14,35,46,45},
                {16,27,49,10},
                {1,3,4}
        };
        int target=1;


    }

    static int search(int[][] arr,int target){


        for (int row = 0; row <arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {

                if(arr[row][col]==target){
                     target++;
                }

            }

        }
        return  target;
    }
}
