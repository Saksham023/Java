package abcd;

import java.util.Arrays;

public class Uncrossed_Lines {
    public static void main(String[] args) {

    }

    public int maxUncrossedLines(int[] nums1, int[] nums2) {
        int [][] dp = new int[nums1.length+1][nums2.length+1];
        Arrays.fill(dp[dp.length-1], 0);
        for(int i=0; i<dp.length; i++){
            dp[i][dp[0].length-1] = 0;
        }

        for(int i=dp.length-2; i>=0; i--){
            for(int j=dp[0].length-2; j>=0; j--){
                if(nums1[i] == nums2[j]){
                    dp[i][j] = dp[i+1][j+1] + 1;
                }
                else{
                    int n = dp[i+1][j];
                    int m = dp[i][j+1];
                    dp[i][j] = Math.max(n, m);
                }
            }
        }

        return dp[0][0];
    }

    public int func(int [] arr1, int [] arr2, int i, int j, int [][] dp){
        if(i==arr1.length || j==arr2.length){
            return 0;
        }

        if(dp[i][j] != -1){
            return dp[i][j];
        }

        int ans = 0;
        if(arr1[i] == arr2[j]){
            ans = func(arr1, arr2, i+1, j+1, dp) + 1;
        }
        else{
            int n = func(arr1, arr2, i+1, j, dp);
            int m = func(arr1, arr2, i, j+1, dp);
            ans = Math.max(n, m);
        }

        return dp[i][j] = ans;
    }
}
