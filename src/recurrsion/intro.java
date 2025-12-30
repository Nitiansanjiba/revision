package recurrsion;

public class intro {
    public static void main (String[] args){
        message();

    }
    static void message(){
        System.out.println("hello mani");
        message1();
    }
    static void message1(){
        System.out.println("hello mani");
        message3();
    }
    static void message3(){
        System.out.println("hello mani");
        message4();
    }
    static void message4(){
        System.out.println("hello mani");
    }
}
