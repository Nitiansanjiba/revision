package ARRAY;

public class BuildArray {

    public static void main(String[] args){
        int[] nums={0,1,4,2,3,5};
        int[] result=MakeArray(nums);
        for (int i = 0; i <nums.length ; i++) {
            System.out.print(result[i]);

        }


    }
    public static int[]  MakeArray(int[] arr){
        int n=arr.length;
        int[] num=new int[n];
        for (int i = 0; i <n ; i++) {
            num[i]=arr[arr[i]];

        }
        return num;
    }
}
