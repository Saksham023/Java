package Lec55;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.TreeMap;

public class HashMap_my {

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        HashMap<String, Integer> map = new HashMap<>();

        // put O(1)
        map.put("Ram", -99);
        map.put("Ram", 90);
        map.put("Rohan", 87);
        map.put("Pooja", 85);
        map.put("Kamal", 90);
        map.put("Amisha", 95);
//        map.put(null, 9);
        // map.put(null, 9);
        System.out.println(map);
//		// Get O(1)
        System.out.println(map.get("Ram"));
//		System.out.println(map.get(null));
//		System.out.println(map.get("Kunal"));
//

        System.out.println(map.remove("Ram"));
        System.out.println(map);


//        Set<String> key = map.keySet();
//        for(String k : key){
//            System.out.println(k);
//        }

        ArrayList<String> l = new ArrayList<>(map.keySet());
        System.out.println(l);
    }

}
