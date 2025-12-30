package Search;

public class Minimum {

    public static void main(String[] args){
        int[] arr={2,5,3,-12,46,67,78,89,90};
        System.out.println(Min(arr));

    }

    static int Min(int[] arr){
        int min=arr[0];
        if(arr.length==0){
            return -1;
        }
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]<min){
                 min=arr[i];
            }

        }
        return min;

    }
}
