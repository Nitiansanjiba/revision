package arrays;

import java.util.ArrayList;
import java.util.Scanner;

public class arrayList {
    public static void main(String[] args){
       ArrayList<Integer> list= new ArrayList<>();
//        list.add(23);
//        list.add(34);
//        list.add(35);
//        list.set(2,48);
//        System.out.println(list.contains(34));
//        System.out.println(list);

        Scanner in=new Scanner(System.in);
        for (int i = 0; i < 6; i++) {

            list.add(in.nextInt());


        }
        for (int i = 0; i < 6; i++) {
            System.out.println(list.get(i));

        }
        System.out.println(list);

    }
}
