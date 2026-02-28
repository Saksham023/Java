package abcd;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Set_Mismatch {
    public static void main(String[] args) {

    }

    public int[] findErrorNums(int[] nums) {
        Map< Integer, Integer > map = new HashMap();
        int dup = -1, missing = 1;
        for (int n: nums) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }
        for (int i = 1; i <= nums.length; i++) {
            if (map.containsKey(i)) {
                if (map.get(i) == 2)
                    dup = i;
            } else
                missing = i;
        }
        return new int[]{dup, missing};
    }



//    public int[] findErrorNums(int[] nums) {
//        int [] arr = new int[nums.length];
//        HashSet<Integer> set = new HashSet<>();
//        int f = -1;
//        for(int i=0; i<nums.length; i++){
//            if(set.contains(nums[i])){
//                f = nums[i];
//            }
//            set.add(nums[i]);
//            arr[nums[i] - 1]++;
//        }
//        int temp = -1;
//        for(int i=0; i<arr.length; i++){
//            if(arr[i] == 0){
//                temp = i+1;
//                break;
//            }
//        }
//        return new int[]{f, temp};
//    }
}
