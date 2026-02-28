package abcd;

import java.util.ArrayList;
import java.util.List;

public class Find_Common_Characters {
    public static void main(String[] args) {

    }


    public List<String> commonChars(String[] words) {
        ArrayList<int []> list = new ArrayList<>();

        for(int i=0; i<words.length; i++){
            int [] arr = new int[26];
            for(int j=0; j<words[i].length(); j++){
                arr[words[i].charAt(j) - 'a']++;
            }
            list.add(arr);
        }

        int [] ans = new int[26];

        for(int i=0; i<26; i++){
            int min = Integer.MAX_VALUE;
            for(int j=0; j<list.size(); j++){
                min = Math.min(list.get(j)[i], min);
            }
            ans[i] = min;
        }

        List<String> final_list = new ArrayList<>();
        for(int i=0; i<26; i++){
            char ch = (char)('a'+i);
            String str = ""+ch;
            int times = ans[i];
            for(int j=0; j<times; j++){
                final_list.add(str);
            }
        }

        return final_list;
    }

}
