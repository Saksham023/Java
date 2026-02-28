package abcd;

import java.util.Stack;

public class Remove_Outermost_Parentheses {
    public static void main(String[] args) {

    }

    // Without Stack (Faster)
//    public String removeOuterParentheses(String s) {
//        StringBuilder ans = new StringBuilder();
//        int count = 0;
//        for (int i = 0; i < s.length(); i++) {
//            if (s.charAt(i) == '(' && (count++)>0)
//                ans.append("(");
//            else if (s.charAt(i) == ')' && (--count)>0)
//                ans.append(")");
//        }
//        return ans.toString();
//    }

    public String removeOuterParentheses(String s) {
        Stack<Character> stack = new Stack<>();
        stack.push(s.charAt(0));
        StringBuilder ans = new StringBuilder();
        for(int i=1; i<s.length(); i++){
            if(s.charAt(i) == '('){
                if(stack.size() > 0){
                    stack.push(s.charAt(i));
                    ans.append('(');
                }
                else{
                    stack.push(s.charAt(i));
                }
            }
            else{
                if(stack.size() > 1){
                    stack.pop();
                    ans.append(')');
                }
                else{
                    stack.pop();
                }
            }
        }
        return ans.toString();
    }
}
