package abcd;

import java.util.Arrays;
import java.util.HashMap;

public class Dungeon_Game {
    public static void main(String[] args) {

    }

    class Solution {
        public int calculateMinimumHP(int[][] dungeon) {
            int [][] dp = new int[dungeon.length+1][dungeon[0].length+1];
            for(int [] a : dp){
                Arrays.fill(a, 10000000);
            }
            return func(dungeon, 0, 0, dp);
        }

        public int func(int [][] dung, int cr, int cc, int [][] dp){
            if(cr>=dung.length || cc>=dung[0].length){
                return Integer.MAX_VALUE;
            }
            if(cr==dung.length-1 && cc==dung[0].length-1){
                if(dung[cr][cc]<0){
                    return (-dung[cr][cc] + 1);
                }
                else{
                    return 1;
                }
            }

            if(dp[cr][cc] != 10000000){
                return dp[cr][cc];
            }

            int right = func(dung, cr, cc+1, dp);
            int down = func(dung, cr+1, cc, dp);

            int curr = Math.min(right, down) - dung[cr][cc];

            if(curr <= 0){
                return dp[cr][cc] = 1;
            }
            else{
                return dp[cr][cc] = curr;
            }
        }
    }
















//    public int calculateMinimumHP(int[][] dungeon) {
//
//    }
//
//    public Pair func(int [][] dung, int cr, int cc){
//
//        Pair right = func(dung, cr, cc+1);
//        Pair down = func(dung, cr+1, cc);
//
//        int min = Math.max(right.min, down.min);
//        int val;
//        if(min == right.min){
//            val = right.val + dung[cr][cc];
//        }
//
//        Pair curr = new Pair();
//    }
//
//    public class Pair{
//        int val;
//        int min;
//        public Pair(int val, int min){
//            this.val = val;
//            this.min = min;
//        }
//    }













//    public int calculateMinimumHP(int[][] dungeon) {
//        int ans = func(dungeon, 0, 0, 0, 0, "");
//        System.out.println(ans);
//        if(ans<0){
//            return (ans*(-1))+1;
//        }
//        else if(ans==0){
//            return 1;
//        }
//        else{
//            return 0;
//        }
////        return func(dungeon, 0, 0, 0, 0);
//    }
//
//    public int func(int [][] dung, int cr, int cc, int val, int min, String str){
//        if(cr<0 || cr>=dung.length || cc<0 || cc>=dung[0].length){
//            return Integer.MIN_VALUE;
//        }
//        val += dung[cr][cc];
//        if(val < min){
//            min = val;
//        }
//        if(cr==(dung.length-1) && cc==(dung[0].length-1)){
//            System.out.println(min+"  "+str);
//            return min;
//        }
//        int right = func(dung, cr, cc+1, val, min, str+'r');
//        int down = func(dung, cr+1, cc, val, min, str+'d');
//
//        return Math.max(right, down);
//    }
}
