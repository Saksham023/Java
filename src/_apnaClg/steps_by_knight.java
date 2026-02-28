package _apnaClg;

import java.util.Arrays;
import java.util.LinkedList;

public class steps_by_knight {
    public static void main(String[] args) {
        int [] arr1 = {6,1};
        int [] arr2 = {2,4};
        System.out.println(minStepToReachTarget(arr1, arr2, 7));
    }

    public static int minStepToReachTarget(int KnightPos[], int TargetPos[], int N)
    {
        // Code here
        boolean [][] board = new boolean[N][N];
        int [][] dp = new int[N][N];
        for(int [] a : dp){
            Arrays.fill(a, -1);
        }
        int ans = func(board, KnightPos[0]-1, KnightPos[1]-1, TargetPos[0]-1, TargetPos[1]-1, dp);
        return ans;
    }

    public static int func(boolean [][] board, int cr, int cc, int er, int ec, int [][] dp){
        if(cr==er && cc==ec){
            return 0;
        }
        if(cr<0 || cr>=board.length || cc<0 || cc>=board.length || board[cr][cc]){
            return Integer.MAX_VALUE/2;
        }

        if(dp[cr][cc] != -1){
            return dp[cr][cc];
        }

        int [] r = {-2,-2,-1,-1,1,1,2,2};
        int [] c = {1,-1,2,-2,2,-2,1,-1};

        int ans = Integer.MAX_VALUE;
        board[cr][cc] = true;
        for(int i=0; i<r.length; i++){
            int val = func(board, cr+r[i], cc+c[i], er, ec, dp)+1;
            ans = Math.min(ans, val);
        }
        board[cr][cc] = false;

        return dp[cr][cc] = ans;
    }
}
