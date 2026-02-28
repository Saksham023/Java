package Lec42;

import Lec41.DynamicQueue;

public class Queue_Reverse {
    public static void main(String[] args) throws Exception {
        DynamicQueue dq = new DynamicQueue();
        dq.Enqueue(10);
        dq.Enqueue(20);
        dq.Enqueue(30);
        dq.Enqueue(40);
        dq.Enqueue(50);
        dq.Dequeue();
        dq.Dequeue();
        dq.Enqueue(60);
        dq.Enqueue(70);
        dq.Display();
        System.out.println("************************************");
        reverse(dq);
        dq.Display();
    }

    private static void reverse(DynamicQueue dq) throws Exception {
        if(dq.IS_empty()){
            return;
        }
        int item = dq.Dequeue();
        reverse(dq);
        dq.Enqueue(item);
    }
}
