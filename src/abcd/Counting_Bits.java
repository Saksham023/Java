package abcd;

public class Counting_Bits {
    public static void main(String[] args) {

    }

    public int[] countBits(int n) {
        int [] arr = new int[n+1];
        arr[0] = 0;
        if(n==0){
            return arr;
        }
        arr[1] = 1;
        if(n==1){
            return arr;
        }

        for(int i=2; i<=n; i*=2){
            arr[i] = 1;
        }

        if(n==2){
            return arr;
        }

        arr[3] = 2;

        int size = 3;
        int ans = 2;
        int time = size-1;
        int temp = time;

        for(int i=5; i<=n; i++){
            if(arr[i] == 1){
                size++;
                ans = 2;
                time = size-1;
                temp = time;
                continue;
            }

            if(temp > 0){
                arr[i] = ans;
                temp--;
            }

            if(temp==0){
                ans++;
                time--;
                temp = time;
            }
        }

        return arr;
    }


    class Solution {
        public boolean stoneGame(int[] piles) {
            int N = piles.length;

            // dp[i+1][j+1] = the value of the game [piles[i], ..., piles[j]].
            int[][] dp = new int[N+2][N+2];
            for (int size = 1; size <= N; ++size)
                for (int i = 0; i + size <= N; ++i) {
                    int j = i + size - 1;
                    int parity = (j + i + N) % 2;  // j - i - N; but +x = -x (mod 2)
                    if (parity == 1)
                        dp[i+1][j+1] = Math.max(piles[i] + dp[i+2][j+1], piles[j] + dp[i+1][j]);
                    else
                        dp[i+1][j+1] = Math.min(-piles[i] + dp[i+2][j+1], -piles[j] + dp[i+1][j]);
                }

            return dp[1][N] > 0;
        }
    }
}
