package abcd;

import java.util.Arrays;

public class zero_1_Knapsack_Problem {
    public static void main(String[] args) {
        int [] wt = {4,5,1};
        int [] val = {1,2,3};
        System.out.println(knapSack(4, wt, val, 3));
    }


    static int knapSack(int W, int wt[], int val[], int n)
    {
        int [][]dp = new int[W+1][n];
        for(int [] a : dp){
            Arrays.fill(a, -1);
        }
        // your code here
        return func(wt, val, W, 0 ,dp);
    }

    public static int interative(int []wt, int [] val, int W, int n){
        int [][] dp = new int[W+1][n+1];

        Arrays.fill(dp[0], 0);
        for(int i=0; i<dp.length; i++){
            dp[i][dp[0].length-1] = 0;
        }

        for(int i=1; i<dp.length; i++){
            for(int j=dp[0].length-2; j>=0; j--){
                int inc = 0, exc = 0;
                if(i >= wt[j]){
                    inc = dp[i-wt[j]][j+1] + val[j];
                }
                exc = dp[i][j+1];

                dp[i][j] = Math.max(inc, exc);
            }
        }

        for(int i=0; i<dp.length; i++){
            for(int j=0; j<dp[0].length; j++){
                System.out.print(dp[i][j] + " ");
            }
            System.out.println();
        }

        return dp[dp.length-1][0];

    }

    public static int func(int [] wt, int [] val, int weight, int idx, int [][] dp){
        if(weight==0 || idx==wt.length){
            return 0;
        }

        if(dp[weight][idx] != -1){
            return dp[weight][idx];
        }

        int inc = 0, exc = 0;
        if(weight >= wt[idx]){
            inc = func(wt, val, weight-wt[idx], idx+1, dp) + val[idx];
        }
        exc = func(wt, val, weight, idx+1, dp);

        return dp[weight][idx] = Math.max(inc, exc);
    }

//    public static int func(int [] wt, int [] val, int weight, int idx, int value, int [][] dp){
//        if(weight==0){
//            return value;
//        }
//        if(idx==wt.length){
//            return value;
//        }
//
//        if(dp[weight][idx] != -1){
//            return dp[weight][idx];
//        }
//
//        int inc = 0, exc = 0;
//        if(weight >= wt[idx]){
//            inc = func(wt, val, weight-wt[idx], idx+1, value+val[idx], dp);
//        }
//        exc = func(wt, val, weight, idx+1, value, dp);
//
//        return dp[weight][idx] = Math.max(inc, exc);
//    }
}
