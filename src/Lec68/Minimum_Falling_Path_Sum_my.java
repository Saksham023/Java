package Lec68;

import java.util.Arrays;

public class Minimum_Falling_Path_Sum_my {
    public static void main(String[] args) {

    }

    public int minFallingPathSum(int[][] matrix) {
        int [][] dp = new int[matrix.length][matrix[0].length];
        for(int [] a : dp){
            Arrays.fill(a, 100000);
        }
        int ans = Integer.MAX_VALUE;
        for(int j=0; j<matrix[0].length; j++){
            int temp = func(matrix, 0, j, dp);
            if(temp < ans){
                ans = temp;
            }
        }
        return ans;
    }

    public int func(int [][] arr, int i, int j, int [][] dp){
        if(j<0 || j>=arr[0].length){
            return Integer.MAX_VALUE;
        }
        if(i == arr.length-1){
            return arr[i][j];
        }

        if(dp[i][j] != 100000){
            return dp[i][j];
        }

        int right = func(arr, i+1, j+1, dp);
        int down = func(arr, i+1, j, dp);
        int left = func(arr, i+1, j-1, dp);

        return dp[i][j] = Math.min(right, Math.min(down, left)) + arr[i][j];
    }
}
