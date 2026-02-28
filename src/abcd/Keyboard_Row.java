package abcd;

import java.util.ArrayList;

public class Keyboard_Row {
    public static void main(String[] args) {

    }

    public String[] findWords(String[] words) {
        ArrayList<String> list = new ArrayList<>();
        String[] arr = {"qwertyuiop", "asdfghjkl", "zxcvbnm"};
//        String first = "qwertyuiop";
//        String second = "asdfghjkl";
//        String third = "zxcvbnm";

        for(int z=0; z<words.length; z++){
            int temp = -1;
            boolean add = true;
            for(int i=0; i<words[z].length(); i++){
                char ch = words[z].charAt(i);
                if(ch>=65 && ch<=90){
                    ch += 32;
                }
                if(i==0){
                    if(arr[0].indexOf(ch) != -1){
                        temp = 0;
                    }
                    else if(arr[1].indexOf(ch) != -1){
                        temp = 1;
                    }
                    else{
                        temp = 2;
                    }
                }
                else{
                    if(arr[temp].indexOf(ch) == -1){
                        add = false;
                        break;
                    }
                }
            }
            if(add){
                list.add(words[z]);
            }
        }
        String[] ans = new String[list.size()];
        for(int i=0; i<list.size(); i++){
            ans[i] = list.get(i);
        }
        return ans;
    }
}
