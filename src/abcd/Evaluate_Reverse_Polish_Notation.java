package abcd;

import java.util.Stack;

public class Evaluate_Reverse_Polish_Notation {
    public static void main(String[] args) {

    }

    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();

        for(int i=0; i<tokens.length; i++){
            if(tokens[i].equals("+") || tokens[i].equals("-") || tokens[i].equals("*") || tokens[i].equals("/")){
                int n1 = stack.pop();
                int n2 = stack.pop();
                int num;
                if(tokens[i].equals("+")){
                    num = n2+n1;
                }
                else if(tokens[i].equals("-")){
                    num = n2-n1;
                }
                else if(tokens[i].equals("/")){
                    num = n2/n1;
                }
                else{
                    num = n2*n1;
                }
                stack.push(num);
            }
            else{
                int temp = Integer.parseInt(tokens[i]);
                stack.push(temp);
            }
        }
        return stack.pop();
    }
}
