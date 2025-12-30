import java.util.Scanner;

public class display {

    public static void main(String[] args){
        int ans=sum2();
        System.out.println(ans);

    }
    static int sum2(){
        Scanner in=new Scanner(System.in);
        System.out.println("enter the two number");
        int num1=in.nextInt();
        int num2=in.nextInt();
        int sum=num1+num2;
        return sum;
    }
}
