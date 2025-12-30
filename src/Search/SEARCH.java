package Search;

public class SEARCH {
     public static void main(String[] args){
         int[] arr={2,4,6,121,46};
         int ans=search(arr,146);
         System.out.println(ans);

     }
     static int search(int[] arr,int target){
         if(arr.length==0){
             return -1;
         }
         for (int index = 0; index < arr.length; index++) {

             if(target==arr[index]){
                 return index;
             }

         }

         return -1;
     }
}
