package Lec65;

import java.util.Arrays;

public class Min_Cost_Climbing_Stairs {
    public static void main(String[] args) {

    }

    public int minCostClimbingStairs(int[] cost) {
        dp = new int[cost.length];
        Arrays.fill(dp, -1);
        return Math.min(funcTD(cost, 0), funcTD(cost, 1));
    }

    int [] dp;

    public int funcTD(int [] arr, int idx){
        if(idx >= arr.length){
            return 0;
        }

        if(dp[idx] != -1){
            return dp[idx];
        }

        int one = funcTD(arr, idx+1);
        int two = funcTD(arr, idx+2);
        return dp[idx] = Math.min(one, two) + arr[idx];
    }
}
