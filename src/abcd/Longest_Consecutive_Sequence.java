package abcd;

import java.util.HashMap;

public class Longest_Consecutive_Sequence {
    public static void main(String[] args) {

    }

    public int longestConsecutive(int[] nums) {
        if(nums.length==0){
            return 0;
        }

        HashMap<Integer, Boolean> map = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            if(map.containsKey(nums[i]-1)){
                map.put(nums[i], false);
            }
            else{
                map.put(nums[i], true);
            }

            if(map.containsKey(nums[i]+1)){
                map.put((nums[i]+1), false);
            }
        }

        int ans = Integer.MIN_VALUE;
        for(int key : map.keySet()){
            if(map.get(key)){
                int count = 1;
                key++;
                while (map.containsKey(key)){
                    count++;
                    key++;
                }

                ans = Math.max(ans, count);
            }
        }

        return ans;
    }
}
