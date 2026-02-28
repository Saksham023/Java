package abcd;

public class House_Robber_II {
    public static void main(String[] args) {

    }

    public int rob(int[] nums) {
        if(nums.length==1){
            return nums[0];
        }
        return Math.max(func(nums, 0, nums.length-1), func(nums, 1, nums.length));
    }

    public int func(int [] nums, int si, int ei){
        if(nums.length <= si+1){
            return nums[si];
        }
        int [] dp = new int[nums.length];
        dp[si] = nums[si];
        dp[si+1] = Math.max(nums[si], nums[si+1]);

        for(int i=(si+2); i<ei; i++){
            int dont_rob = dp[i-1];
            int rob = dp[i-2] + nums[i];
            dp[i] = Math.max(dont_rob, rob);
        }

        int ans = 0;
        for(int i=0; i<dp.length; i++){
            if(dp[i] > ans){
                ans = dp[i];
            }
        }
        return ans;
    }
}
