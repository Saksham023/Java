package abcd;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Stack;
import java.util.TreeMap;

public class Car_Fleet {
    public static void main(String[] args) {
        int[] pos = {0, 4, 2};
        int[] speed = {2, 1, 3};
    }

    class Solution {
        public int carFleet(int target, int[] position, int[] speed) {
            int [][] info = new int[position.length][2];

            for(int i=0; i<position.length; i++){
                info[i][0] = target - position[i];
                info[i][1] = speed[i];
            }

            Arrays.sort(info, new Comparator<int[]>() {
                @Override
                public int compare(int[] o1, int[] o2) {
                    return o1[0] - o2[0];
                }
            });

            float [] arr = new float[position.length];
            int idx = 0;
            for(int [] a : info){
                float time = (float)(((float)(a[0]))/((float)(a[1])));
                arr[idx] = time;
                idx++;
            }

            Stack<Float> stack = new Stack<>();

            for(int i=0; i<arr.length; i++){
                if(stack.isEmpty() || stack.peek() < arr[i]){
                    stack.push(arr[i]);
                }
            }

            return stack.size();
        }
    }


//    public  static  int carFleet(int target, int[] position, int[] speed) {
//        if(position.length == 1){
//            return 1;
//        }
//        float [][] arr = new float[position.length][3];
//
//        for(int i=0; i< position.length; i++){
//            arr[i][0] = position[i];
//            arr[i][1] = speed[i];
//        }
//
//        Arrays.sort(arr, new Comparator<float[]>() {
//            @Override
//            public int compare(float[] o1, float[] o2) {
//                if(o1[0] < o2[0]){
//                    return 1;
//                }
//                else{
//                    return -1;
//                }
//            }
//        });
//        int ans = 1;
//        arr[0][2] = (target-arr[0][0])/arr[0][1];
//        for(int i=1; i<arr.length; i++){
//            if(arr[i][0] == arr[i-1][0]){
//                if(arr[i][1] < arr[i-1][1]){
//                    ans++;
//                    arr[i][2] = (target-arr[i][0])/arr[i][1];
//                }
//                else{
//                    arr[i][2] = arr[i-1][2];
//                }
//            }
//            else{
//                float temp = (target-arr[i][0])/arr[i][1];
//
//                    if(temp > arr[i-1][2]){
//                        ans++;
//                        arr[i][2] = temp;
//                    }
//                    else{
//                        arr[i][2] = arr[i-1][2];
//                    }
//
//
//            }
//        }
//
//        return ans;
//    }
}
