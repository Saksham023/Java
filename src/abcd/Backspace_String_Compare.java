package abcd;

import java.util.Stack;

public class Backspace_String_Compare {
    public static void main(String[] args) {

    }

    public boolean backspaceCompare(String s, String t) {
        Stack<Character> stack = new Stack<>();
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) == '#'){
                if(!stack.isEmpty()){
                    stack.pop();
                }
            }
            else{
                stack.push(s.charAt(i));
            }
        }

        Stack<Character> stack1 = new Stack<>();
        for(int i=0; i<t.length(); i++){
            if(t.charAt(i) == '#'){
                if(!stack1.isEmpty()){
                    stack1.pop();
                }
            }
            else{
                stack1.push(t.charAt(i));
            }
        }

        if(stack.size() != stack1.size()){
            return false;
        }
        if(stack1.isEmpty() && stack.isEmpty()){
            return true;
        }
        while(!stack.isEmpty()){
            char ch1 = stack.pop();
            char ch2 = stack1.pop();

            if(ch1 != ch2){
                return false;
            }
        }
        return true;
    }
}
