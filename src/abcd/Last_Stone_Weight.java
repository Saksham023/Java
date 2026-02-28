package abcd;

import java.util.Collections;
import java.util.PriorityQueue;

public class Last_Stone_Weight {
    public static void main(String[] args) {

    }

    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        for(int n : stones){
            heap.add(n);
        }

        while(heap.size() > 1){
            int a = heap.remove();
            int b = heap.remove();
            if(a > b){
                int temp = a-b;
                heap.add(temp);
            }
        }

        if(heap.isEmpty()){
            return 0;
        }
        else{
            return heap.remove();
        }
    }
}
