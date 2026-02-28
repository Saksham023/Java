package abcd;

import java.util.LinkedList;

public class Design_Circular_Deque {
    public static void main(String[] args) {

    }

    class MyCircularDeque {

        LinkedList<Integer> q;
        int size;
        int max_size;

        public MyCircularDeque(int k) {
            q = new LinkedList<>();
            size = 0;
            max_size = k;
        }

        public boolean insertFront(int value) {
            if(size < max_size){
                q.addFirst(value);
                size++;
                return true;
            }
            else{
                return false;
            }
        }

        public boolean insertLast(int value) {
            if(size < max_size){
                q.addLast(value);
                size++;
                return true;
            }
            else{
                return false;
            }
        }

        public boolean deleteFront() {
            if(size>0){
                q.removeFirst();
                size--;
                return true;
            }
            else{
                return false;
            }
        }

        public boolean deleteLast() {
            if(size>0){
                q.removeLast();
                size--;
                return true;
            }
            else{
                return false;
            }
        }

        public int getFront() {
            if(size>0){
                return q.getFirst();
            }
            else{
                return -1;
            }
        }

        public int getRear() {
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
