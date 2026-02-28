package abcd;

import java.util.LinkedList;

public class Design_Circular_Queue {
    public static void main(String[] args) {

    }

    class MyCircularQueue {

        LinkedList<Integer> q;
        int size;
        int max_size;

        public MyCircularQueue(int k) {
            q = new LinkedList<>();
            size = 0;
            max_size = k;
        }

        public boolean enQueue(int value) {
            if(size < max_size){
                q.addLast(value);
                size++;
                return true;
            }
            else{
                return false;
            }
        }

        public boolean deQueue() {
            if(size>0){
                q.removeFirst();
                size--;
                return true;
            }
            else{
                return false;
            }
        }

        public int Front() {
            if(size>0){
                return q.getFirst();
            }
            else{
                return -1;
            }
        }

        public int Rear() {
            if(size>0){
                return q.getLast();
            }
            else{
                return -1;
            }
        }

        public boolean isEmpty() {
            return size==0;
        }

        public boolean isFull() {
            return size==max_size;
        }
    }
}
