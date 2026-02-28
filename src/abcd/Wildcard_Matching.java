package abcd;

import Lec23.Fact;

import java.util.Arrays;

public class Wildcard_Matching {
    public static void main(String[] args) {

    }

    public boolean isMatch(String s, String p) {
        int [][][] dp = new int[s.length()+1][p.length()+1][2];
        for(int [][] a : dp){
            for(int [] b : a){
                Arrays.fill(b, -1);
            }
        }

        return func(s,p, 0, 0, false, dp);
    }

    public boolean func(String s, String p, int i, int j, boolean canExclude, int [][][] dp){
        int third = -1;
        if(canExclude){
            third = 1;
        }
        else{
            third = 0;
        }
        if(i==s.length() && j==p.length()){
            return true;
        }
        if(i==s.length()){
            if(p.charAt(j) == '*'){
                boolean temp = func(s, p, i, j+1, false, dp);
                if(temp){
                    dp[i][j][third] = 1;
                }
                else{
                    dp[i][j][third] = 0;
                }
                return temp;
            }
            else{
                return false;
            }
        }
        if(j==p.length() && !canExclude){
            return false;
        }

        if(canExclude && j==p.length()){
            boolean temp = func(s,p, i+1, j, true, dp);
            if(temp){
                dp[i][j][third] = 1;
            }
            else{
                dp[i][j][third] = 0;
            }
            return temp;
        }

        if(dp[i][j][third] != -1){
            int val = dp[i][j][third];
            if(val==0){
                return false;
            }
            else if(val==1){
                return true;
            }
        }

//        if (p.charAt(j) == '?') {
//            return func(s, p, i+1, j+1, false);
//        }
        if(p.charAt(j) == '*'){
            boolean temp = func(s, p, i, j+1, true, dp);
            if(temp){
                dp[i][j][third] = 1;
            }
            else{
                dp[i][j][third] = 0;
            }
            return temp;
        }

        if(canExclude){
            boolean inc = false;
            boolean exc = false;
            if(s.charAt(i) == p.charAt(j) || p.charAt(j) == '?'){
                inc = func(s, p, i+1, j+1, false, dp);
            }
            exc = func(s, p, i+1, j, true, dp);

            boolean temp = inc || exc;
            if(temp){
                dp[i][j][third] = 1;
            }
            else{
                dp[i][j][third] = 0;
            }
            return temp;
        }
        else{
            if(s.charAt(i) == p.charAt(j) || p.charAt(j) == '?'){
                boolean temp = func(s, p, i+1, j+1, false, dp);
                if(temp){
                    dp[i][j][third] = 1;
                }
                else{
                    dp[i][j][third] = 0;
                }
                return temp;
            }
            else{
                return false;
            }
        }
    }
}
