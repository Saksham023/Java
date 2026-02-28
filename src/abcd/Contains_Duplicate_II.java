package abcd;

import Lec56.Hashmap;

import java.util.HashMap;

public class Contains_Duplicate_II {
    public static void main(String[] args) {

    }

    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
//        Hashmap<Integer, Integer> map = new Hashmap<>();
        int n = nums.length;
        for(int i=0; i<n; i++){
            if(map.containsKey(nums[i])){
                if(Math.abs(map.get(nums[i])-i) <= k){
                    return true;
                }
                else{
                    map.put(nums[i], i);
                }
            }
            else{
                map.put(nums[i], i);
            }
        }
        return false;
    }






    // TLE
//    public boolean containsNearbyDuplicate(int[] nums, int k) {
//        for(int i=0; i<nums.length; i++){
//            for(int j=(i+1); j<nums.length; j++){
//                if(nums[i] == nums[j]){
//                    int temp = Math.abs(i-j);
//                    if(temp <= k){
//                        return true;
//                    }
//                    break;
//                }
//            }
//        }
//        return false;
//    }
}
