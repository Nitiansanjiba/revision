import java.util.Scanner;

public class sum {
    public static void main(String[] args){
        multy();
        greeting();

    }
    static void multy(){
        Scanner in= new Scanner(System.in);
        System.out.println("enter the two number");
        int num1=in.nextInt();
        int num2=in.nextInt();
        int multy=num1*num2;
        System.out.println("the product is:"+ multy);
    }

    static void greeting(){
        System.out.println("hello sanmani");
    }
}
