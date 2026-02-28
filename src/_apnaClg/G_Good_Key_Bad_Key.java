package _apnaClg;

import java.util.Arrays;
import java.util.Scanner;

public class G_Good_Key_Bad_Key {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0){
            int n = sc.nextInt();
            int k = sc.nextInt();

            int [] arr = new int[n];
            for(int i=0; i<n; i++){
                arr[i] = sc.nextInt();
            }

            long [][] dp = new long[n+1][33];
            for(long [] a : dp){
                Arrays.fill(a, -1000000);
            }
            long ans = func(arr, k, 0, 0, dp);
            System.out.println(ans);

        }
    }

    public static long func(int [] arr, int cost, int bad_used, int idx, long [][] dp){
        if(idx==arr.length){
            return 0;
        }

        if(bad_used>32){
            return 0;
        }
        if(dp[idx][bad_used] != -1000000){
            return dp[idx][bad_used];
        }

        long good = (long) (func(arr, cost, bad_used, idx+1, dp) + (arr[idx]/(Math.pow(2, bad_used))) - cost);
        long bad = (long) (func(arr, cost, bad_used+1, idx+1, dp) + (arr[idx]/(Math.pow(2, bad_used+1))));

        return dp[idx][bad_used] = Math.max(good, bad);
    }

}
