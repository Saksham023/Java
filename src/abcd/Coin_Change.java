package abcd;

import java.util.Arrays;

public class Coin_Change {
    public static void main(String[] args) {
        int [] arr = {1,2,5};
        System.out.println(coinChange(arr, 100));
    }

    public static int coinChange(int[] coins, int amount) {
        int [] dp = new int[amount+1];
        Arrays.fill(dp, -10);
        return func(coins, amount, dp);
    }

    public static int func(int [] arr, int amount, int [] dp){
        System.out.println(amount);
        if(amount==0){
            return 0;
        }
        if (dp[amount] != -10){
            return dp[amount];
        }
        boolean minus_one = true;
        int ans = Integer.MAX_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i] <= amount){
                int temp = func(arr, amount-arr[i], dp);
                if(temp!=-1){
                    minus_one = false;
                    temp++;
                    if(temp < ans){
                        ans = temp;
                    }
                }
            }
        }
        if(minus_one){
            return dp[amount]=-1;
        }
        return dp[amount]=ans;
    }

//    public static int func(int [] arr, int amount){
//        System.out.println(amount);
//        if(amount==0){
//            return 0;
//        }
//        boolean minus_one = true;
//        int ans = Integer.MAX_VALUE;
//        for(int i=0; i<arr.length; i++){
//            if(arr[i] <= amount){
//                int temp = func(arr, amount-arr[i]);
//                if(temp!=-1){
//                    minus_one = false;
//                    temp++;
//                    if(temp < ans){
//                        ans = temp;
//                    }
//                }
//            }
//        }
//        if(minus_one){
//            return -1;
//        }
//        return ans;
//    }
}
