package Lec42;

import Lec41.DynamicQueue;

public class Stack_Using_Queue {
    private DynamicQueue primary;
    private DynamicQueue helper;

    public Stack_Using_Queue(){
        this.primary = new DynamicQueue();
        this.helper = new DynamicQueue();
    }

    public boolean is_empty(){
        return primary.IS_empty();
    }

    public int size(){
        return primary.size();
    }

    public void push(int item) throws Exception {
        while(!primary.IS_empty()){
            int temp = primary.Dequeue();;
            helper.Enqueue(temp);
        }
        primary.Enqueue(item);
        while(!helper.IS_empty()){
            int temp = helper.Dequeue();
            primary.Enqueue(temp);
        }
    }

    public int pop() throws Exception {
        return primary.Dequeue();
    }

    public int peek() throws Exception {
        return primary.getFront();
    }


}
