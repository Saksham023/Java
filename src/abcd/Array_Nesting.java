package abcd;

import java.util.HashSet;

public class Array_Nesting {
    public static void main(String[] args) {

    }

    public int arrayNesting(int[] nums) {
        int ans = Integer.MIN_VALUE;
        boolean [] visited = new boolean[nums.length];
        for(int idx = 0; idx<nums.length; idx++){
            if(visited[idx]){
                continue;
            }
            HashSet<Integer> set = new HashSet<>();
            int temp = idx;
            while(!set.contains(idx)){
                set.add(nums[temp]);
                visited[temp] = true;
                temp = nums[temp];
            }
            int si = set.size();
            if(si==nums.length){
                return si;
            }
            ans = Math.max(ans, si);
        }
        return ans;
    }
}
