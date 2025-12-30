package String;

public class palli {

    public static void main(String[] args){
        int num2=1212;
        if(ispalli(num2)){
            System.out.println("this is pallindrom number"+ num2);
        }else{
            System.out.println("not palindrom");
        }

    }
    static boolean ispalli(int num){
      int orginal= num;
      int reverse=0;
      while (num !=0){
          int digit= num%10;
           reverse=reverse*10+digit;
           num=num/10;
      }
      return orginal==reverse;
    }
}
