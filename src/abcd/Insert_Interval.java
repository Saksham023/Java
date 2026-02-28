package abcd;

import java.util.Arrays;
import java.util.Comparator;

public class Insert_Interval {
    public static void main(String[] args) {

    }

    class Solution {
        public int[][] insert(int[][] intervals, int[] newInterval) {
            int [][] arr = new int[intervals.length+1][2];
            arr = Arrays.copyOf(intervals, intervals.length+1);
            arr[intervals.length] = newInterval;

            Arrays.sort(arr, new Comparator<int[]>() {
                @Override
                public int compare(int[] o1, int[] o2) {
                    return o1[0] - o2[0];
                }
            });

            int i =0;
            int j = 1;

            while (j < arr.length){
                if(arr[i][1] >= arr[j][0]){
                    arr[i][1] = Math.max(arr[i][1], arr[j][1]);
                    j++;
                }
                else{
                    i++;
                    arr[i] = arr[j];
                    j++;
                }
            }

            return Arrays.copyOf(arr, i+1);

        }
    }
}
