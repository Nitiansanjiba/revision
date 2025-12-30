import java.util.Scanner;

public class arNub {

    public static void main(String[] args) {



        Scanner in=new Scanner(System.in);
        int n= in.nextInt();
        System.out.println(armNumber(n));


        for (int i = 100; i < 1000; i++) {
            if(armNumber(i)){
                System.out.println(i);
            }

        }

    }


    static boolean  armNumber( int n){
     int orginal=n;
        int sum=0;
        while(n>0){
            int rem=n%10;
            n=n/10;
            sum=sum+rem*rem*rem;

        }
        return (sum==orginal);
    }

}
