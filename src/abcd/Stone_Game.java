package abcd;

import java.util.Arrays;

public class Stone_Game {
    public static void main(String[] args) {

    }

    public boolean stoneGame(int[] piles) {
        int [][] dp = new int[piles.length][piles.length];
        for(int [] a : dp){
            Arrays.fill(a, -300000);
        }
        return func(piles, 0, piles.length - 1, true, dp) > 0;
    }

    public int func(int [] arr, int i, int j, boolean alice, int [][] dp){
        if(i > j){
            return 0;
        }

        if(dp[i][j] != -300000){
            return dp[i][j];
        }

        int beg, end;
        if(alice){
            beg = arr[i] + func(arr, i+1, j, false, dp);
            end = arr[j] + func(arr, i, j-1, false, dp);
            return dp[i][j] = Math.max(beg, end);
        }
        else{
            beg = func(arr, i+1, j, true, dp) - arr[i];
            end = func(arr, i, j-1, true, dp) - arr[j];
            return dp[i][j] = Math.min(beg, end);
        }
    }
}
