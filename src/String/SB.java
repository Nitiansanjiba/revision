package String;

public class SB {
    public static void main(String[] args){
        StringBuilder sm= new StringBuilder();
        for (int i = 0; i < 26; i++) {
            char ch= (char)('a'+i);
            sm.append(ch);

        }
        System.out.println(sm.toString());
    }
}
