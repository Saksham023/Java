package Lec68;

import java.util.Arrays;

public class Minimum_Path_Sum_my {
    public static void main(String[] args) {

    }

    public int minPathSum(int[][] grid) {
        int [][] dp = new int[grid.length][grid[0].length];
        for(int [] a : dp){
            Arrays.fill(a, -1);
        }
        return func(grid, 0, 0, dp);
    }

    public int func_BU(int [][] arr){
        int row = arr.length;
        int col = arr[0].length;
        int [][] dp = new int[row+1][col+1];
        for(int i=0; i<arr.length; i++){
            dp[i][col] = Integer.MAX_VALUE;
        }

        for(int j=0; j<arr[0].length; j++){
            dp[row][j] = Integer.MAX_VALUE;
        }
        dp[row-1][col-1] = arr[row-1][col-1];

        for(int i=(row-1); i>=0; i--){
            for(int j=(col-1); j>=0; j--){
                if(i==row-1 && j==col-1){
                    continue;
                }

                int down = dp[i+1][j];
                int right = dp[i][j+1];

                dp[i][j] = Math.min(down, right) + arr[i][j];
            }
        }

        return dp[0][0];
    }

    public int func(int [][] arr, int i, int j, int [][] dp){
        if(i==arr.length-1 && j==arr[0].length-1){
            return arr[i][j];
        }

        if(i>=arr.length || j>=arr[0].length){
            return Integer.MAX_VALUE;
        }

        if(dp[i][j] != -1){
            return dp[i][j];
        }

        int right = func(arr, i, j+1, dp);
        int down = func(arr, i+1, j, dp);

        return dp[i][j] = Math.min(right, down) + arr[i][j];
    }
}
