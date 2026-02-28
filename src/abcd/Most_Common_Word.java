package abcd;

import java.beans.FeatureDescriptor;
import java.util.ArrayList;
import java.util.HashMap;

public class Most_Common_Word {
    public static void main(String[] args) {

    }

    public String mostCommonWord(String paragraph, String[] banned) {
        HashMap<String , Integer> map = new HashMap<>();
        StringBuilder temp = new StringBuilder();
        for(int i=0; i<paragraph.length(); i++){
            char ch = paragraph.charAt(i);
            if(ch>='A' && ch<='Z'){
                ch = (char)(ch + 32);
                temp.append(ch);
            }
            else if((ch>='a' && ch<='z')){
                temp.append(ch);
            }
            else{
                if(temp.length()>0){
                    map.put(temp.toString(), map.getOrDefault(temp.toString(), 0) + 1);
                }
                temp = new StringBuilder();
            }
        }
        if(temp.length()>0){
            map.put(temp.toString(), map.getOrDefault(temp.toString(), 0) + 1);
        }

        ArrayList<String> rem = new ArrayList<>();
        int count = -1;
        for(String str : map.keySet()){
            if(map.get(str) > count && !con(str, banned)){
                count = map.get(str);
            }
            if(con(str, banned)){
                rem.add(str);
            }
        }

        for(String st : rem){
            map.remove(st);
        }

        for(String str : map.keySet()){
            if(map.get(str) == count){
                return str;
            }
        }

        return "";
    }

    public boolean con(String str, String[] arr){
        for (String s : arr) {
            if (s.equals(str)) {
                return true;
            }
        }
        return false;
    }
}
