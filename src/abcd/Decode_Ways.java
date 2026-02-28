package abcd;

import java.util.Arrays;

public class Decode_Ways {
    public static void main(String[] args) {

    }

    public int numDecodings(String s) {
        int [][] dp = new int[s.length()][s.length()];
        for(int [] a : dp){
            Arrays.fill(a, -1);
        }
        return func(s, 0, 0, dp)+func(s,0,1, dp);
    }

    public int func(String str, int si, int ei, int [][] dp){
        if(si>=str.length() || ei>=str.length()){
            return 0;
        }
        if(str.charAt(si) == '0'){
            return 0;
        }
        int num = Integer.parseInt(str.substring(si, ei+1));
        if(num<1 || num>26){
            return 0;
        }
        if(ei==str.length()-1){
            return 1;
        }

        if(dp[si][ei] != -1){
            return dp[si][ei];
        }

        int one = func(str, ei+1, ei+1, dp);
        int two = func(str, ei+1, ei+2, dp);

        return dp[si][ei] = one+two;
    }
}
