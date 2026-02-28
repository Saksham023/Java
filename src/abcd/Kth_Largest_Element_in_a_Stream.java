package abcd;

import java.util.LinkedHashSet;
import java.util.PriorityQueue;

public class Kth_Largest_Element_in_a_Stream {
    public static void main(String[] args) {

    }

    class KthLargest {
        PriorityQueue<Integer> heap;
        int kn;
        public KthLargest(int k, int[] nums) {
            heap = new PriorityQueue<>();
            this.kn = k;
            for(int n : nums){
                heap.add(n);
            }
            while(heap.size() > kn){
                heap.remove();
            }
        }

        public int add(int val) {
            heap.add(val);
            if(heap.size() > kn){
                heap.remove();
            }
            return heap.peek();
        }
    }
}
