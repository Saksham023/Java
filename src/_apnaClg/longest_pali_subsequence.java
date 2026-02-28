package _apnaClg;

import java.util.Arrays;

public class longest_pali_subsequence {

    public static void main(String[] args) {
        System.out.println(longestPalinSubseq("bbabcbcab"));
    }
        public static int longestPalinSubseq(String S)
        {
            //code here
            int [][] dp = new int[S.length()+1][S.length()+1];
            for(int [] a : dp){
                Arrays.fill(a, -1);
            }
            int ans = func(S, 0, S.length()-1, dp);
            // for(int i=0; i<dp.length(); i++){
            //     for(int j=0; j<dp.length(); j++){
            //         System.out.print(dp[i][j]+" ");
            //     }
            //     System.out.println();
            // }
            return ans;
        }

        public static int func(String s, int si, int ei, int [][] dp){
            if(si > ei){
                return 0;
            }
            if(si==ei){
                return 1;
            }

            if(dp[si][ei] != -1){
                return dp[si][ei];
            }

            int ans = 0;
            if(s.charAt(si) == s.charAt(ei)){
                ans = func(s, si+1, ei-1, dp) + 2;
            }
            else{
                ans = Math.max(func(s, si+1, ei, dp), func(s, si, ei-1, dp));
            }
            return dp[si][ei] = ans;
        }
}
