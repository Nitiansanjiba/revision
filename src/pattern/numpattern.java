package pattern;

public class numpattern {
    public static void main(String[] args){

      Nump(9);
    }
    static void Nump(int n){
        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <=i ; j++) {
                System.out.print(j+ " ");
                
            }
            System.out.println();
            
        }
    }
}
