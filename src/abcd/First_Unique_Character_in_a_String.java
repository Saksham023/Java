package abcd;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

public class First_Unique_Character_in_a_String {
    public static void main(String[] args) {

    }

    public int firstUniqChar(String s) {
        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for(char ch : map.keySet()){
            if(map.get(ch) == 1){
                return s.indexOf(ch);
            }
        }

        return -1;
    }
}
