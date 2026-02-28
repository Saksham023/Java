package abcd;

import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

public class Distant_Barcodes {
    public static void main(String[] args) {

    }

    public int[] rearrangeBarcodes(int[] barcodes) {
        if(barcodes.length == 1 || barcodes.length == 2){
            return barcodes;
        }
        Arrays.sort(barcodes);
        PriorityQueue<Integer> min_heap = new PriorityQueue<>();
        PriorityQueue<Integer> max_heap = new PriorityQueue<>(Collections.reverseOrder());
        int mid = barcodes[barcodes.length/2];
        if(mid == barcodes[barcodes.length/2 - 1]){
            for(int n : barcodes){
                min_heap.add(n);
                max_heap.add(n);
            }
            int i = 0;
            while(i< barcodes.length){
                if(i%2==1){
                    barcodes[i] = max_heap.remove();
                }
                else{
                    barcodes[i] = min_heap.remove();
                }
                i++;
            }
        }
        else{
            for(int n : barcodes){
                min_heap.add(n);
                max_heap.add(n);
            }
            int i = 0;
            while(i< barcodes.length){
                if(i%2==0){
                    barcodes[i] = max_heap.remove();
                }
                else{
                    barcodes[i] = min_heap.remove();
                }
                i++;
            }
        }
        return barcodes;
    }
}
