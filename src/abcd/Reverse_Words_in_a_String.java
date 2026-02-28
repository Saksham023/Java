package abcd;

import java.util.ArrayList;

public class Reverse_Words_in_a_String {
    static class Solution {
        public static String reverseWords(String s) {
            ArrayList<String> list = new ArrayList<>();
            StringBuilder temp = new StringBuilder();
            for(int i=0; i<s.length(); i++){
                if(s.charAt(i) == ' ' && (list.size()==0 && temp.length()==0)){
                    continue;
                }
                if(s.charAt(i) != ' '){
                    temp.append(s.charAt(i));
                }
                if(s.charAt(i) == ' '){
                    list.add(temp.toString());
                    temp = new StringBuilder();
                }
            }
            list.add(temp.toString());
            StringBuilder ans = new StringBuilder();
            for(int i=list.size()-1; i>=0; i--){
                if(list.get(i).equals("")){
                    continue;
                }
                if(i!=0){
                    ans.append(list.get(i));
                    ans.append(' ');
                }
                else{
                    ans.append(list.get(i));
                }
            }
            return ans.toString();
        }

        public static void main(String[] args) {
            System.out.println(reverseWords("  hello world  "));
        }
    }
}
