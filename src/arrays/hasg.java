package arrays;

import java.util.HashMap;
import java.util.HashSet;
import java.util.TreeMap;

public class hasg {
    public static void main(String[] args){
        HashMap<String,Integer> map=new HashMap<>();
        map.put("sanu",45);
        map.put("sanjeev",56);
        System.out.println(map.get("sanu"));
        HashSet<Integer> set= new HashSet<>();
        set.add(2);
        set.add(213); set.add(22); set.add(23);
        set.add(24); set.add(127);
        System.out.println(set);


    }
}
