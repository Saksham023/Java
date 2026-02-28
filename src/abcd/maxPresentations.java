package abcd;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class maxPresentations {
    public static void main(String[] args) {
        List<Integer> l1 = new ArrayList<>();
        l1.add(6);
        l1.add(1);
        l1.add(2);
        l1.add(3);

        List<Integer> l2 = new ArrayList<>();
        l2.add(8);
        l2.add(9);
        l2.add(4);
        l2.add(7);

        System.out.println(maxPresentations(l1, l2));
    }

    public static int maxPresentations(List<Integer> scheduleStart, List<Integer> scheduleEnd) {
        // Write your code here
        int [][] arr = new int[scheduleEnd.size()][2];
        for(int i=0; i<scheduleEnd.size(); i++){
            arr[i][0] = scheduleStart.get(i);
        }

        for(int i=0; i<scheduleEnd.size(); i++){
            arr[i][1] = scheduleEnd.get(i);
        }

        Arrays.sort(arr, new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                return Integer.compare(o1[1], o2[1]);
            }
        });

        int ans = 0;
        int end = 0;

        for(int i=0; i<arr.length; i++){
            if(arr[i][0] >= end){
                ans++;
                end = arr[i][1];
            }
        }
        return ans;
    }
}
