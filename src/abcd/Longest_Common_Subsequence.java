package abcd;

import java.util.Arrays;

public class Longest_Common_Subsequence {
    public static void main(String[] args) {

    }

    public int longestCommonSubsequence(String text1, String text2) {
        int [][] dp = new int[text1.length()+1][text2.length()+1];

        Arrays.fill(dp[dp.length-1], 0);
        for(int i=0; i< dp.length; i++){
            dp[i][dp[0].length-1] = 0;
        }

        for(int i=dp.length-2; i>=0; i--){
            for(int j=dp[0].length-2; j>=0; j--){
                if(text1.charAt(i) == text2.charAt(j)){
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
}
