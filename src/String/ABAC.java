package String;

public class ABAC {
    public static void main(String[] args){
        String series="";
        for (int i = 26; i > 0; i--) {
            char ch= (char)('a'+i);
            series = series+ch;
//            System.out.println(series);

        }
        System.out.println(series);
    }
}
