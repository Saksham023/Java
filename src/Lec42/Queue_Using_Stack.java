package Lec42;

import Lec41.DynaimcStack;

public class Queue_Using_Stack {
     private DynaimcStack Primary;
     private DynaimcStack Helper;

     public Queue_Using_Stack(){
         Primary = new DynaimcStack();
         Helper = new DynaimcStack();
     }

     public boolean is_empty(){
         return Primary.Is_empty();
     }

     public int size(){
         return Primary.size();
     }
     // O(1)
     public void enqueue(int item) throws Exception {
         Primary.push(item);
     }

     public int dequeue() throws Exception {
         while(Primary.size()>1){
             int temp = Primary.pop();
             Helper.push(temp);
         }
         int item = Primary.pop();
         while (!Helper.Is_empty()){
             int temp = Helper.pop();;
             Primary.push(temp);
         }
         return item;
     }

     public int get_front() throws Exception {
         while(Primary.size()>1){
             int temp = Primary.pop();
             Helper.push(temp);
         }
         int item = Primary.peek();
         while (!Helper.Is_empty()){
             int temp = Helper.pop();
             Primary.push(temp);
         }
         return item;
     }
}
