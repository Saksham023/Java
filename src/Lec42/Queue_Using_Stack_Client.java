package Lec42;

public class Queue_Using_Stack_Client {
    public static void main(String[] args) throws Exception {
        Queue_Using_Stack qs = new Queue_Using_Stack();
        qs.enqueue(10);
        qs.enqueue(20);
        qs.enqueue(30);
        qs.enqueue(40);
        qs.enqueue(50);
        System.out.println(qs.get_front());
        System.out.println(qs.dequeue());
        System.out.println(qs.get_front());
    }
}
