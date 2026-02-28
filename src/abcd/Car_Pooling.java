package abcd;

import java.util.*;

public class Car_Pooling {
    public static void main(String[] args) {

    }

    public boolean carPooling(int[][] trips, int capacity) {
        int [] arr = new int[1001];

        for(int [] temp : trips){
            arr[temp[1]] += temp[0];
            arr[temp[2]] -= temp[0];
        }

        int curr = 0;
        for(int i=0; i<1001; i++){
            curr += arr[i];
            if(curr > capacity){
                return false;
            }
        }

        return true;
    }


    // Slower
//    public boolean carPooling(int[][] trips, int capacity) {
//        Arrays.sort(trips, new Comparator<int[]>() {
//            @Override
//            public int compare(int[] o1, int[] o2) {
//                return Integer.compare(o1[1], o2[1]);
//            }
//        });
//
//        TreeMap<Integer, Integer> map = new TreeMap<>();
//        int max = Integer.MIN_VALUE;
//        int curr = 0;
//
//        for(int i=0; i<trips.length; i++){
//            System.out.println(map);
//            System.out.println(curr);
//            int time = trips[i][1];
//            ArrayList<Integer> rem = new ArrayList<>();
//            for(int k : map.keySet()){
//                System.out.println(k);
//                if(k > time){
//                    break;
//                }
//                curr -= map.get(k);
//                rem.add(k);
//            }
//            for(int n : rem){
//                map.remove(n);
//            }
//            curr += trips[i][0];
//            map.put(trips[i][2], map.getOrDefault(trips[i][2], 0) + trips[i][0]);
//            if(curr > max){
//                max = curr;
//            }
//        }
//        System.out.println(max);
//
//        return max<=capacity;
//    }
}
