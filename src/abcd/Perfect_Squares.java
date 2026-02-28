package abcd;

import java.util.ArrayList;
import java.util.Arrays;

public class Perfect_Squares {
    public static void main(String[] args) {

    }

    public int numSquares(int n) {

        ArrayList<Integer> list = new ArrayList<>();
        for(int i=1; (i*i)<=n; i++){
            list.add(i*i);
        }
        int [][] dp = new int[n+1][list.size()+1];
        for(int [] a : dp){
            Arrays.fill(a, -1);
        }
        return func(list, n, 0, dp);
    }

    public int func(ArrayList<Integer> list, int sum, int idx, int [][] dp){
        if(sum==0){
            return 0;
        }
        if(idx >= list.size()){
            return 100000000;
        }

        if(dp[sum][idx] != -1){
            return dp[sum][idx];
        }

        int inc = 1000000;
        int exc = 1000000;
        if(list.get(idx) <= sum){
            inc = func(list, sum-list.get(idx), idx, dp) + 1;
            exc = func(list, sum, idx+1, dp);
        }
        return dp[sum][idx] = Math.min(inc, exc);
    }














//    public int numSquares(int n) {
//        ArrayList<Integer> list = new ArrayList<>();
//        for(int i=1; (i*i)<=n; i++){
//            list.add(i*i);
//        }
//
//        return func(list, n, 0, "");
//    }
//
//    public int func(ArrayList<Integer> list, int sum, int idx, String str){
//        if(idx >= list.size() || sum<0){
//            return 100000000;
//        }
//        if(sum==0){
//            return 0;
//        }
//
//        int inc = func(list, sum-list.get(idx), idx, str+list.get(idx)) + 1;
//        int exc = func(list, sum, idx+1, str);
//        return Math.min(inc, exc);
//    }
}
