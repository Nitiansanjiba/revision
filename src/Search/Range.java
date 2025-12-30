package Search;

public class Range {

    public static void main(String[] args){
        int [] arr={1,2,4,5,7,8};
        int target=5;

        System.out.println(range(arr,target,2,5));

    }
    static int range(int[] arr,int target,int start,int end){
        if(arr.length==0){
            return -1;
        }
        for (int index = 0; index <=end; index++) {
            if(target==arr[index]){

                return index;
            }

        }
        return -1;
    }
}
