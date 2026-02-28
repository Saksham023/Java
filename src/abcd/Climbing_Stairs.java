package abcd;

import java.util.Arrays;

public class Climbing_Stairs {
    public static void main(String[] args) {

    }

    public int climbStairs(int n) {
        int [] dp = new int[n+1];
        Arrays.fill(dp, -1);
        return func(n, 0, dp);
    }

    public int func(int n, int stair, int [] dp){
        if(n==stair){
            return 1;
        }
        if(stair>n){
            return 0;
        }

        if(dp[stair] != -1){
            return dp[stair];
        }

        int one = func(n,stair+1, dp);
        int two = func(n,stair+2, dp);

        return dp[stair] = one + two;
    }
}
