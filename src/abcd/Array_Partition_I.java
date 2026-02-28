package abcd;

import java.util.Arrays;

public class Array_Partition_I {
    public static void main(String[] args) {

    }

    public int arrayPairSum(int[] nums) {
        Arrays.sort(nums);
        int ans = 0;
        for(int i=0; i<nums.length; i+=2){
            ans += nums[i];
        }
        return ans;
    }
}
