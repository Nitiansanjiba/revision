package arrays;

public class Maxvalue {
    public static void main(String[] args)
    { int[] arr={2,6,4,78,34};
        System.out.println(Max(arr));



    }static int  Max( int[] arr){
        int maxval=arr[0];
        for (int i = 1; i <arr.length ; i++){

            if(arr[i]>maxval){
                maxval=arr[i];
            }

        }
     return maxval;

    }
}




