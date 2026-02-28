package Lec57;

import java.util.*;
public class temp {
    public static void main(String[] args) {
        String str = "caba";

        HashMap<Character, Integer> map = new HashMap<>();
        for(int i = 0 ; i<str.length(); i++)
        {
            char ch = str.charAt(i);
            if(map.containsKey(ch)) {
                map.put(ch, map.get(ch)+1);
            }
            else {
                map.put(ch, 1);
            }
        }
        Permutation2(str,"",map);
    }

    private static void Permutation2(String ques, String ans, HashMap<Character, Integer> map) {
        if(ques.length()==0) {
            System.out.println(ans);
            return;
        }
        ArrayList<Character> arr = new ArrayList<>();
        HashMap<Character, Integer> map2 = new HashMap<>(map);
        for(int i = 0 ; i < ques.length() ; i++) {
            char ch = ques.charAt(i);

            if(map.get(ch)>1) {
                map.put(ch, map.get(ch)-1);
                arr.add(ch);
            }
            else {
                map2.put(ch, map2.get(ch)-1);
                String s1 = ques.substring(0, i);
                String s2 = ques.substring(i+1);

                Permutation2(s1+s2, ans+ch, map2);
                map2.put(ch, map2.get(ch)+1);
            }
        }
        for(int i=0; i<arr.size(); i++){
            map.put(arr.get(i), map.get(arr.get(i))+1);
        }
    }
}