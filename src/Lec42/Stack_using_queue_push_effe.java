package Lec42;

import Lec41.DynamicQueue;

public class Stack_using_queue_push_effe {
    private DynamicQueue primary;
    private DynamicQueue secondary;

    public Stack_using_queue_push_effe(){
        primary = new DynamicQueue();
        secondary = new DynamicQueue();
    }

    public boolean is_empty(){
        return primary.IS_empty();
    }

    public int size(){
        return primary.size();
    }

    public void push(int item) throws Exception {
        primary.Enqueue(item);
    }

    public int pop() throws Exception {
        if(this.is_empty()){
            throw new Exception("Stack khali hai");
        }
        while(primary.size() > 1){
            int temp = primary.Dequeue();
            secondary.Enqueue(temp);
        }
        int item = primary.Dequeue();
        while (!secondary.IS_empty()){
            int temp = secondary.Dequeue();
            primary.Enqueue(temp);
        }

        return item;
    }

    public int peek() throws Exception {
        if(this.is_empty()){
            throw new Exception("Stack khali hai");
        }
        int item = -1;
        while(!primary.IS_empty()){
            int temp = primary.Dequeue();
            secondary.Enqueue(temp);
            item = temp;
        }
        while (!secondary.IS_empty()){
            int temp = secondary.Dequeue();
            primary.Enqueue(temp);
        }

        return item;
    }
}
