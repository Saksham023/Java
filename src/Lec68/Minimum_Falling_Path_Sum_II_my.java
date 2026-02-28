package Lec68;

import java.util.Arrays;

public class Minimum_Falling_Path_Sum_II_my {
    public static void main(String[] args) {

    }

    public int minFallingPathSum(int[][] grid) {
        int [][] dp = new int[grid.length][grid[0].length];
        for(int [] a : dp){
            Arrays.fill(a, 100000);
        }
        int ans = Integer.MAX_VALUE;
        for(int i=0; i<grid[0].length; i++){
            ans = Math.min(ans, func(grid, 0, i, dp));
        }
        return ans;
    }

    public int func(int [][] arr, int i, int j, int [][] dp){
        if(i==arr.length-1){
            return arr[i][j];
        }

        if(dp[i][j] != 100000){
            return dp[i][j];
        }

        int ans = Integer.MAX_VALUE;
        for(int col = 0; col<arr[0].length; col++){
            if(col==j){
                continue;
            }
            ans = Math.min(ans, func(arr, i+1, col, dp));
        }

        return dp[i][j] = ans+arr[i][j];
    }
}
