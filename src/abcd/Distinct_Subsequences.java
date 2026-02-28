package abcd;

import java.util.Arrays;
import java.util.HashMap;

public class Distinct_Subsequences {
    public static void main(String[] args) {

    }

    public int numDistinct(String s, String t) {
        int [][] dp = new int[s.length()][t.length()];
        for(int [] a : dp){
            Arrays.fill(a, -1);
        }
        return func(s, t, 0, 0, dp);
    }

    public int func(String s, String t, int i, int j, int [][] dp){
        if(j==t.length()){
            return 1;
        }
        if(i==s.length()){
            return 0;
        }

        if(dp[i][j] != -1){
            return dp[i][j];
        }

        int inc = 0;
        int exc = 0;

        if(s.charAt(i) == t.charAt(j)){
            inc = func(s, t, i+1, j+1, dp);
        }
        exc = func(s, t, i+1, j, dp);

        return dp[i][j] = inc+exc;
    }






    // DP used but TLE
//    public int numDistinct(String s, String t) {
//        HashMap<String, int []> map = new HashMap<>();
//        return func(s, 0, "", t, map);
//    }
//
//    public int func(String s, int idx, String ans, String com, HashMap<String, int []> map){
//        if(idx==s.length()){
//            if(ans.equals(com)){
//                return 1;
//            }
//            return 0;
//        }
//
//        if(map.containsKey(ans)){
//            if(map.get(ans)[idx]!=-1){
//                return map.get(ans)[idx];
//            }
//        }
//
//        int inc = func(s, idx+1, ans+s.charAt(idx), com, map);
//        int exc = func(s, idx+1, ans, com, map);
//        if(map.containsKey(ans)){
//            map.get(ans)[idx] = inc + exc;
//        }
//        else{
//            int [] arr = new int[s.length()];
//            Arrays.fill(arr, -1);
//            arr[idx] = inc + exc;
//            map.put(ans, arr);
//        }
//
//        return map.get(ans)[idx];
//    }
}
