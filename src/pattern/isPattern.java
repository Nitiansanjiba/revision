package pattern;

public class isPattern {
    public static void main(String[] args){
//        pattern(5);
        pattern1(3);
        pattern(5);

    }
    static void pattern1(int n){
        for (int row = 1; row <=n; row++) {
            for (int j =1; j<=n; j++) {
                System.out.print(" *");

            }
            System.out.println();


        }
    }
    static void pattern(int n){
        for (int row = 1; row <=n; row++) {
            for (int j =1; j<=row; j++) {
                System.out.print(" *");

            }
            System.out.println();


        }
    }


}
