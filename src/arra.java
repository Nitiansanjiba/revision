import java.util.Arrays;
import java.util.Scanner;

public class arra {
    public static void main(String[] args){

        Scanner in=new Scanner(System.in);
        int [] arr= new int[5];

        for (int i = 0; i < arr.length; i++) {
            arr[i]=in.nextInt();
            arr[2]=23;
            System.out.println(Arrays.toString(arr));


        } System.out.println(Arrays.toString(arr));

//        String[] str=new String[4];
//        for (int i = 0; i < str.length; i++) {
//            str[i]= in.next();
//
//        }
//        System.out.println(Arrays.toString(str));
//

    }


}
