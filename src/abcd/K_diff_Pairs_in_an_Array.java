package abcd;

import java.util.HashMap;
import java.util.HashSet;

public class K_diff_Pairs_in_an_Array {
    public static void main(String[] args) {

    }

    class Solution {
        public int findPairs(int[] nums, int k) {
            HashMap<Integer, Integer> map = new HashMap<>();
            for(int i=0; i<nums.length; i++){
                map.put(nums[i], i);
            }

            HashSet<Integer> visited = new HashSet<>();
            System.out.println(map);

            int ans = 0;

            for(int i=0; i<nums.length; i++){
                if(visited.contains(nums[i])){
                    continue;
                }
                visited.add(nums[i]);
                int less = nums[i] - k;
//                int more = nums[i] + k;

                if(map.containsKey(less)){
                    if(map.get(less) != i){
                        ans++;
                    }
                }
            }

            return ans;
        }
    }
}
