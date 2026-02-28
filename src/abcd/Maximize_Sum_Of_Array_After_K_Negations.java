package abcd;

import java.util.Arrays;

public class Maximize_Sum_Of_Array_After_K_Negations {
    public static void main(String[] args) {

    }

    public int largestSumAfterKNegations(int[] nums, int k) {
        Arrays.sort(nums);
        int idx = 0;
//        int min = nums[0];
        for(int i=1; i<=k; i++){
            nums[idx] *= -1;
            if(idx < (nums.length-1) && nums[idx+1] < nums[idx]){
                idx = idx+1;
//                min = nums[idx];
            }
        }

        int ans = 0;
        for (int num : nums) {
            ans += num;
        }

        return ans;
    }
}
