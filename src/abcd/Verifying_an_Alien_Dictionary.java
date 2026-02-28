package abcd;

import java.util.HashMap;

public class Verifying_an_Alien_Dictionary {
    public static void main(String[] args) {

    }

    public boolean isAlienSorted(String[] words, String order) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0; i<order.length(); i++){
            map.put(order.charAt(i), i+1);
        }

        for(int i=0; i<words.length-1; i++){
            if(swap(words[i], words[i+1], map)){
                return false;
            }
        }
        return true;
    }

    public boolean swap(String s1, String s2, HashMap<Character, Integer> map){
        if(s1.equals(s2)){
            return false;
        }
        int i = 0, j=0;
        while(i<s1.length() && j<s2.length()){
            if(map.get(s1.charAt(i)) > map.get(s2.charAt(j))){
                return true;
            }
            else if(map.get(s1.charAt(i)) < map.get(s2.charAt(j))){
                return false;
            }
            i++;
            j++;
        }
        if(j==s2.length()){
            return true;
        }
        return false;
    }
}
