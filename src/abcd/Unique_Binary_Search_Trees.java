package abcd;

import java.util.Arrays;

public class Unique_Binary_Search_Trees {
    public static void main(String[] args) {

    }

    public int numTrees(int n) {
        int [][] dp = new int[n+1][n+1];
        for(int [] a : dp){
            Arrays.fill(a, -1);
        }
        return func(1, n, dp);
    }

    public int func(int si, int ei, int [][] dp){
        if(si>=ei){
            return 1;
        }

        if(dp[si][ei] != -1){
            return dp[si][ei];
        }

        int ans = 0;
        for(int i=si; i<=ei; i++){
            int temp = 1;
            temp *= func(si, i-1, dp);
            temp *= func(i+1, ei, dp);
            ans += temp;
        }

        return dp[si][ei] = ans;
    }
}
