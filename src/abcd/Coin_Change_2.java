package abcd;

import java.util.Arrays;

public class Coin_Change_2 {
    public static void main(String[] args) {

    }

    public int change(int amount, int[] coins) {
        int [][] dp = new int[amount+1][coins.length];
        for(int [] row : dp){
            Arrays.fill(row, -1);
        }
        return func(coins, amount, 0, dp);
    }

    public int func(int[] arr, int amount, int idx, int[][] dp) {
        if(amount==0){
            return 1;
        }
        if(idx == arr.length){
            return 0;
        }

        if(dp[amount][idx] != -1){
            return dp[amount][idx];
        }

        int inc = 0;
        if(arr[idx] <= amount){
            inc = func(arr, amount-arr[idx], idx, dp);
        }
        int exc = func(arr, amount, idx+1, dp);

        return dp[amount][idx] = inc + exc;
    }




//    public int func(int [] arr, int amount, int idx, int [][] dp){
//        if(amount==0){
//            return 1;
//        }
//        if(dp[amount][idx] != -1){
//            return dp[amount][idx];
//        }
//        int ans = 0;
//        for(int i=0; i<=idx; i++){
//            if(arr[i] <= amount){
//                ans += func(arr, amount-arr[i], i, dp);
//            }
//        }
//        return dp[amount][idx]=ans;
//    }
}
