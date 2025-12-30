package OOPS;

public class oop2 {
    public static void main(String[] args){
        Monekey name=new Monekey();
        name.walk();
        horse name1=new horse();
        name1.walk();
        sanjeev name3=new sanjeev();
        name3.sum(2,4);


    }
}
 abstract class  animal{
     public  void walk(){
        System.out.println(" has two legs");
    }


}
class Monekey extends animal{
  public   void walk(){
        System.out.println("can jump");
    }
}
class horse extends animal{
    public void walk(){
        System.out.println("can run");
    }
}




class sanjeev extends animal{
    public void sum(int n,int n2){

        System.out.println("hello adika kam kareni please");
    }
}
interface Animal{
    void walk();
    void sum();
}
