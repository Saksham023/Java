package abcd;

import java.util.Stack;

public class Validate_Stack_Sequences {
    public static void main(String[] args) {

    }

    public boolean validateStackSequences(int[] pushed, int[] popped) {
        int i = 0;
        int j = 0;

        Stack<Integer> stack = new Stack<>();

        while (j<popped.length){
            int to_pop = popped[j];
            while (stack.isEmpty() || stack.peek() != to_pop){
                if(i==pushed.length){
                    return false;
                }
                stack.push(pushed[i]);
                i++;
            }

            stack.pop();
            j++;
        }

        return true;
    }
}
