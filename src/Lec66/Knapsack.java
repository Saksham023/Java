package Lec66;

import java.util.Arrays;

public class Knapsack {
	public static void main(String[] args) {
		int val = 4;
		int[] wt = { 1, 2, 3, 2, 2 };
		int[] cost = { 8, 4, 0, 5, 3 };

		System.out.println(Knapsack_Rec(wt, cost, val, 0));
		System.out.println(Knapsack_BU(wt, cost, val));
		System.out.println(Knapsack_Back(wt, cost, val, wt.length - 1));

	}

	public static int interative(int []wt, int [] val, int W, int n){
		int [][] dp = new int[W+1][n+1];

		Arrays.fill(dp[0], 0);
		for(int i=0; i<dp.length; i++){
			dp[i][dp[0].length-1] = 0;
		}

		for(int i=1; i<dp.length; i++){
			for(int j=dp[0].length-2; j>=0; j--){
				int inc = 0, exc = 0;
				if(i >= wt[j]){
					inc = dp[i-wt[j]][j+1] + val[j];
				}
				exc = dp[i][j+1];

				dp[i][j] = Math.max(inc, exc);
			}
		}

		for(int i=0; i<dp.length; i++){
			for(int j=0; j<dp[0].length; j++){
				System.out.print(dp[i][j] + " ");
			}
			System.out.println();
		}

		return dp[dp.length-1][0];

	}



	public static int Knapsack_Rec(int[] wt, int[] cost, int val, int i) {
		if (val == 0 || i == wt.length) {
			return 0;
		}

		int inc = 0;
		int exc = 0;
		if (val >= wt[i]) {
			inc = Knapsack_Rec(wt, cost, val - wt[i], i + 1) + cost[i];
		}
		exc = Knapsack_Rec(wt, cost, val, i + 1);

		return Math.max(inc, exc);

	}

	public static int Knapsack_BU(int[] wt, int[] cost, int val) {
		int[][] dp = new int[val + 1][cost.length + 1];

		for (int v = 1; v <= val; v++) {
			for (int i = 1; i <= wt.length; i++) {
				int inc = 0;
				int exc = 0;
				if (v >= wt[i - 1]) {
					inc = dp[v - wt[i - 1]][i - 1] + cost[i - 1];
				}
				exc = dp[v][i - 1];
				dp[v][i] = Math.max(inc, exc);

			}

		}
		return dp[val][cost.length];

	}

	public static int Knapsack_Back(int[] wt, int[] cost, int val, int i) {
		if (val == 0 || i < 0) {
			return 0;
		}

		int inc = 0;
		int exc = 0;
		if (val >= wt[i]) {
			inc = Knapsack_Back(wt, cost, val - wt[i], i - 1) + cost[i];// dp[val-wt[i][i-1]
		}
		exc = Knapsack_Back(wt, cost, val, i - 1);// dp[val] [i-1]

		return Math.max(inc, exc);

	}



}
