package Lec42;

import java.util.LinkedList;

public class Queue_Reverse_Prac {
    public static void main(String[] args) {
        LinkedList<Integer> q = new LinkedList<>();

        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);

        System.out.println(q);
        Reverse(q);
        System.out.println(q);
    }

    private static void Reverse(LinkedList<Integer> q) {
        if(q.isEmpty()){
            return;
        }
        int item = q.remove();
        Reverse(q);
        q.add(item);
    }
}
