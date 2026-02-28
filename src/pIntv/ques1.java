package pIntv;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Scanner;

public class ques1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.next();

        System.out.println(func(str));

    }

    public static LinkedHashMap<Character, Pair> func(String str){
        LinkedHashMap<Character, Pair> map = new LinkedHashMap<>();

        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            if(!map.containsKey(ch)){
                map.put(ch, new Pair());
            }
            map.get(ch).arr.add(i);
        }

        return map;
    }

    public static class Pair{
        ArrayList<Integer> arr = new ArrayList<>();

        @Override
        public String toString() {
            return "{count : "+arr.size()+", index : [" + arr +"]}";
        }
    }
}
