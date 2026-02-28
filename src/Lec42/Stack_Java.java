package Lec42;

import java.util.Scanner;
import java.util.Stack;

public class Stack_Java {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Stack<Integer> s = new Stack<>();
        s.push(10);
        s.push(20);
        s.push(30);
        System.out.println(s.peek());
        System.out.println(s.size());
        System.out.println(s);


    }
}