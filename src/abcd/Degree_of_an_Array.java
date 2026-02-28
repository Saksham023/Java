package abcd;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;

public class Degree_of_an_Array {
    public static void main(String[] args) {
        int [] arr = {1,2,2,3,1};
        findShortestSubArray(arr);
    }

    public static int findShortestSubArray(int[] nums) {
        HashMap<Integer, Integer> right = new HashMap<>(), left = new HashMap<>(), count = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            left.putIfAbsent(nums[i], i);
            right.put(nums[i], i);
            count.put(nums[i], count.getOrDefault(nums[i], 0)+1);
        }
        int ans = nums.length;
        int deg = Collections.max(count.values());
        for(int x : count.keySet()){
            if(count.get(x) == deg){
                ans = Math.min(ans, right.get(x) - left.get(x) + 1);
            }
        }
        return ans;
    }
}
