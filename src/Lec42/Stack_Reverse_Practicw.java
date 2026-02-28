package Lec42;

import java.util.Stack;

public class Stack_Reverse_Practicw {
    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        s.push(5);

        System.out.println(s);
        Reverse(s);
        System.out.println(s);
    }

    public static void Reverse(Stack<Integer> stack){
        if(stack.isEmpty()){
            return;
        }

        int item = stack.pop();
        Reverse(stack);
        InsertDown(stack, item);
    }

    private static void InsertDown(Stack<Integer> stack, int item) {
        if(stack.isEmpty()){
            stack.push(item);
            return;
        }

        int i = stack.pop();
        InsertDown(stack, item);
        stack.push(i);
    }
}
