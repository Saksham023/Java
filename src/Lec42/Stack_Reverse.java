package Lec42;

import java.util.Stack;

public class Stack_Reverse {
    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        s.push(50);
        System.out.println(s);
        Reverse(s);
        System.out.println(s);

    }

    public static void Reverse(Stack <Integer> s){
        if(s.isEmpty()){
            return;
        }
        int item = s.pop();
        Reverse(s);
        insert_down(s, item);
    }

    private static void insert_down(Stack<Integer> s, int item) {
        if(s.isEmpty()){
            s.push(item);
            return;
        }
        int temp = s.pop();
        insert_down(s,item);
        s.push(temp);
    }

}
