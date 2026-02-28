package abcd;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Knight_Probability_in_Chessboard {
    public static void main(String[] args) {

    }

    class Solution {
        public double knightProbability(int n, int k, int row, int column) {
            double [][][] dp = new double[k+1][n+1][n+1];
            for(double[][] b : dp){
                for(double [] a : b){
                    Arrays.fill(a, -1);
                }
            }
            double fav_out = inside(n,k,row,column, dp);
            double tot_out = Math.pow(8,k);

            return fav_out/tot_out;
        }

        public double inside(int n, int k, int row, int col, double [][][] dp){
            if(k==0){
                return 1;
            }

            if(dp[k][row][col] != -1){
                return dp[k][row][col];
            }

            List<Pair> list = func(n, row, col);
            double ans = 0;
            for(int i=0; i<list.size(); i++){
                ans += inside(n, k-1, list.get(i).r, list.get(i).c, dp);
            }

            return dp[k][row][col] = ans;
        }

        public List<Pair> func(int size, int row, int col){
            List<Pair> ans = new ArrayList<>();
            int [] r = {-2,-2,-1,-1,1,1,2,2};
            int [] c = {1,-1,2,-2,2,-2,1,-1};

            for(int i=0; i<r.length; i++){
                int ro = row+r[i];
                int co = col+c[i];

                if(ro>=0 && ro<size && co>=0 && co<size){
                    ans.add(new Pair(ro,co));
                }
            }

            return ans;
        }

        public class Pair{
            int r;
            int c;

            public Pair(){}

            public Pair(int r, int c){
                this.r = r;
                this.c = c;
            }
        }
    }
}
