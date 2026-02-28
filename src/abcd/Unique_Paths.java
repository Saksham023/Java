package abcd;

public class Unique_Paths {
    public static void main(String[] args) {

    }

    class Solution {
        public int uniquePaths(int m, int n) {
            int [][] dp = new int[m][n];
            return func(0,0,m-1, n-1, dp);
        }

        public int func(int cr, int cc, int er, int ec, int [][] dp){
            if(cr==er && cc==ec){
                return 1;
            }
            if(cr>er || cc>ec){
                return 0;
            }

            if(dp[cr][cc] != 0){
                return dp[cr][cc];
            }

            int ans = 0;
            ans += func(cr+1, cc, er, ec, dp);
            ans += func(cr, cc+1, er, ec, dp);

            return dp[cr][cc] = ans;
        }
    }





//    class Solution {
//        public int uniquePaths(int row, int col) {
//            int n = row+col-2;
//            int r = Math.min(row-1,col-1);
//            int c = r;
//            int num = 1;
//            int den =1;
//            int ans =1;
//            for(int i = 0; i<c; i++){
//                num = num * n;
//                den = den * r;
//                int [] sim =  simplify(num,den);
//                num = sim[0];
//                den = sim[1];
//                r--;
//                n--;
//            }
//            ans = num/den;
//            return ans;
//        }
//        public int[] simplify(int num, int den){
//
//            int min = Math.min(num, den);
//            for(int i = 2; i<=min ;){
//                if(num%i==0&&den%i==0){
//                    num = num/i;
//                    den = den/i;
//                }
//                else{
//                    i++;
//                }
//            }
//            int arr[] = new int[2];
//            arr[0] = num;
//            arr[1] = den;
//            return arr;
//        }
//        public long fact(int n){
//            long prod =1;
//            while(n>0){
//                prod *= n;
//                n--;
//            }
//            return prod;
//        }
//
//    }

//    public int uniquePaths(int m, int n) {
//        int a = (m+n)-2;
//        int max = Math.max(m, n);
//        int min = Math.min(m, n);
//        long nu = 1;
//        for(int i=max; i<=a; i++){
//            nu *= i;
//        }
//        long de = fact(min-1);
//        System.out.println(nu);
//        System.out.println(de);
//        return (int)(nu/de);
//    }
//
//    public int fact(int n){
//        if(n==0){
//            return 1;
//        }
//        return n*fact(n-1);
//    }





// TLE - Using Backtracking
//    public int uniquePaths(int m, int n) {
//        boolean [][] board = new boolean[m][n];
//        return func(board, 0,0 );
//    }
//
//    public int func(boolean [][] board, int cr, int cc){
//        if(cr==(board.length-1) && cc==(board[0].length-1)){
//            return 1;
//        }
//        if(cr>= board.length || cc>=board[0].length){
//            return 0;
//        }
//
//        int a = 0;
//        board[cr][cc] = true;
//        a+=func(board, cr+1, cc);
//        a+=func(board, cr, cc+1);
//        board[cr][cc] = false;
//        return a;
//    }
}
