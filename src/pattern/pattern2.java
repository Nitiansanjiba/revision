package pattern;

public class pattern2 {
    public static void main(String[] args){
        pattern1(4);

    }
    static void pattern1(int n){
        for (int row = 1; row <=n ; row++) {
            for (int j = 1; j <=n-row+1 ; j++) {
                System.out.print(" *");

            }
            System.out.println();

        }
    }
}
