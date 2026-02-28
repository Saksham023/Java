package abcd;

import java.util.ArrayList;

public class Reverse_Only_Letters {
    public static void main(String[] args) {

    }

    public String reverseOnlyLetters(String s) {
        ArrayList<Integer> list = new ArrayList<>();

        for(int i=0; i<s.length() ; i++){
            char ch = s.charAt(i);
            if(!((ch>=65 && ch<=90) || (ch>=97 && ch<=122))){
                list.add(i);
            }
        }

        System.out.println(list);

        char [] arr = new char[s.length()];
        int idx = 0;

        for(int i=s.length()-1; i>=0; i--){
            while(list.contains(idx)){
                arr[idx] = s.charAt(idx);
                idx++;
            }
            char ch = s.charAt(i);
            if(!((ch>=65 && ch<=90) || (ch>=97 && ch<=122))){
                continue;
            }

            arr[idx] = s.charAt(i);
            idx++;
        }
        for(int i = idx; i<s.length(); i++){
            if(list.contains(i)){
                arr[i] = s.charAt(i);
                idx++;
            }
        }

        return new String(arr);
    }
}
