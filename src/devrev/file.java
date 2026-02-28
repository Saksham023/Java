package devrev;

import java.util.Arrays;

public class file {
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5,6,1};
        int k = 3;
        int [][] dp = new int[arr.length+1][arr.length+1];
        for(int [] a : dp){
            Arrays.fill(a, -1);
        }
        System.out.println(func(arr,0,arr.length-1,k, dp));
    }

    public static int func(int [] arr, int si, int ei, int k, int [][] dp){
        if(k==0){
            return 0;
        }
        if(si>ei){
            return Integer.MIN_VALUE;
        }

        if(dp[si][ei] != -1){
            return dp[si][ei];
        }

        int beg = func(arr, si+1, ei, k-1, dp) + arr[si];
        int end = func(arr, si, ei-1, k-1, dp) + arr[ei];
        return dp[si][ei] = Math.max(beg, end);
    }
}
