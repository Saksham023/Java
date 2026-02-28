package abcd;

import java.util.Stack;

public class Remove_All_Adjacent_Duplicates_In_String {
    public static void main(String[] args) {

    }

    public String removeDuplicates(String s) {
        Stack<Character> stack = new Stack<>();
        char [] arr = s.toCharArray();
        for(char ch : arr){
            if(stack.isEmpty()){
                stack.push(ch);
            }
            else{
                if(stack.peek() == ch){
                    stack.pop();
                }
                else{
                    stack.push(ch);
                }
            }
        }

        StringBuilder ans = new StringBuilder();
        while(!stack.isEmpty()){
            char ch = stack.pop();
            ans.insert(0, ch);
        }
        return ans.toString();
    }
}