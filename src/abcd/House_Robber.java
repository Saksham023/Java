package abcd;

import java.util.Arrays;

public class House_Robber {
    public static void main(String[] args) {

    }

    public int rob(int[] nums) {
        int [] dp = new int[nums.length];
        Arrays.fill(dp,-1);
        return func(nums, 0, nums.length, dp);
    }

    public int func(int [] arr, int idx, int end, int [] dp){
        if(idx >= end){
            return 0;
        }

        if(dp[idx] != -1){
            return dp[idx];
        }

        int rob = func(arr, idx+2, end, dp) + arr[idx];
        int dont = func(arr, idx+1, end, dp) ;

        return dp[idx] = Math.max(rob, dont);
    }


    // DP BU
    public int funcDP_BU(int [] arr){
        if(arr.length==1){
            return arr[0];
        }
        int [] dp = new int[arr.length];
        dp[0] = arr[0];
        dp[1] = Math.max(arr[0], arr[1]);

        for(int i=2; i<arr.length; i++){
            int dont_rob = dp[i-1];
            int rob  = dp[i-2] + arr[i];
            dp[i] = Math.max(dont_rob, rob);
        }

        return dp[arr.length-1];
    }


    // DP TD
    public int funcDP_TD(int [] arr, int idx, int [] dp){
        if(idx>=arr.length){
            return 0;
        }

        if(dp[idx] != -1){
            return dp[idx];
        }

        int dont_rob = funcDP_TD(arr, idx+1, dp);
        int rob = funcDP_TD(arr, idx+2, dp) + arr[idx];

        return dp[idx] = Math.max(rob, dont_rob);
    }


    // Recursion Bottoms Up
    int ans = Integer.MIN_VALUE;
    public void funcTD(int [] arr, int idx, int sum){
        if(idx>=arr.length){
            if(sum > ans){
                ans = sum;
            }
            return;
        }

        funcTD(arr, idx+2, sum+arr[idx]);
        funcTD(arr, idx+1, sum);
    }


    // Recursion Top Down
    public int funcBU(int [] arr, int idx){
        if(idx>=arr.length){
            return 0;
        }

        int dont_rob = funcBU(arr, idx+1);
        int rob = funcBU(arr, idx+2) + arr[idx];

        return Math.max(rob, dont_rob);
    }

}
