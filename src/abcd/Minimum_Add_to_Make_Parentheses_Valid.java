package abcd;

import java.util.Stack;

public class Minimum_Add_to_Make_Parentheses_Valid {
    public static void main(String[] args) {

    }

    public int minAddToMakeValid(String s) {
        int wrong_close = 0;
        int left_open = 0;

        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) == '('){
                left_open++;
            }
            else{
                if(left_open==0){
                    wrong_close++;
                }
                else{
                    left_open--;
                }
            }
        }

        return left_open+wrong_close;
    }

//      "()))(("

    // Slower
//    public int minAddToMakeValid(String s) {
//        Stack<Character> stack = new Stack<>();
//
//        for(int i=0; i<s.length(); i++){
//            if(stack.isEmpty()){
//                stack.push(s.charAt(i));
//            }
//            else{
//                if(stack.peek() == s.charAt(i)){
//                    stack.push(s.charAt(i));
//                }
//                else{
//                    if(stack.peek() == '('){
//                        stack.pop();
//                    }
//                    else{
//                        stack.push(s.charAt(i))
//                    }
//                }
//            }
//        }
//
//        return stack.size();
//    }
}
