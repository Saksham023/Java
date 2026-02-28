package _apnaClg;

import java.util.Arrays;

public class edit_distance {
    class Solution {
        public int editDistance(String s, String t) {
            // Code here
            int [][] dp = new int[s.length()+1][t.length()+1];
            for(int [] a : dp){
                Arrays.fill(a, -1);
            }

            int ans = func(s, t, 0, 0, dp);
            for(int i=0; i<s.length(); i++){
                for(int j=0; j<t.length(); j++){
                    System.out.print(dp[i][j]+" ");
                }
                System.out.println();
            }
            return ans;
        }

        public int func(String s, String t, int i, int j, int [][] dp){
            if(i==s.length() && j==t.length()){
                return 0;
            }
            if(i==s.length() || j==t.length()){
                return 10000000;
            }

            if(dp[i][j] != -1){
                return dp[i][j];
            }

            int ans = Integer.MAX_VALUE;
            if(s.charAt(i) == t.charAt(j)){
                ans = func(s, t, i+1, j+1, dp);
            }
            else{
                int replace = func(s, t, i+1, j+1, dp) + 1;
                int ins = func(s, t, i, j+1, dp) + 1;
                int rem = func(s, t, i+1, j, dp) + 1;
                ans = Math.min(Math.min(ans, replace), Math.min(ins, rem));
            }

            return dp[i][j] = ans;
        }
    }
}