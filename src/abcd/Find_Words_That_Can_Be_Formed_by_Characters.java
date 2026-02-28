package abcd;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class Find_Words_That_Can_Be_Formed_by_Characters {
    public static void main(String[] args) {

    }

    public HashMap<Character, Integer> make_map(String chars){
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0; i<chars.length(); i++){
            map.put(chars.charAt(i), map.getOrDefault(chars.charAt(i), 0)+1);
        }
        return map;
    }

    public int countCharacters(String[] words, String chars) {
        HashMap<Character, Integer> map = make_map(chars);
        ArrayList<String> list = new ArrayList<>();

        for(int i=0; i<words.length; i++){
            boolean add = true;
            HashMap<Character, Integer> temp = make_map(words[i]);
            for(char ch : temp.keySet()){
                if(map.containsKey(ch)){
                    if(map.get(ch) < temp.get(ch)){
                        add = false;
                        break;
                    }
                }
                else{
                    add = false;
                    break;
                }
            }
            if(add){
                list.add(words[i]);
            }
        }

        int ans = 0;
        for(int i=0; i<list.size(); i++){
            ans += list.get(i).length();
        }

        return ans;
    }
}
