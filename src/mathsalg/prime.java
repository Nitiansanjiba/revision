package mathsalg;

import java.util.Arrays;

public class prime {
    public static void main(String[] args) {

        int[] arr = {4, 6, 5, 8,};
       boolean hasPrime= false;
        for(int nums:arr){
            if(isPrime(nums)){
                hasPrime= true;
                break;
            }
        }
        System.out.println(" prime number is"+hasPrime);
        System.out.println(hasPrime);
    }

    public static boolean isPrime(int n){
        if(n<=1){
            return false;
        }
        if(n==2){
            return true;

        }
        for (int i = 3; i <Math.sqrt(n) ; i++) {
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
}
