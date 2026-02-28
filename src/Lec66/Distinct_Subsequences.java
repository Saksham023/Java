package Lec66;

import java.util.Arrays;

public class Distinct_Subsequences {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "rabbbit";
		String t = "rabbit";
		System.out.println(numDistinct(s, t, 0, 0));

		int [][] dp = new int[s.length()][t.length()];
		for(int [] a : dp){
			Arrays.fill(a, -1);
		}
		func(s, t, 0, 0, dp);
	}

	public static int func(String s, String t){
		int [][] dp = new int[s.length()+1][t.length()+1];
		for(int i=0; i<dp[0].length; i++){
			dp[dp.length-1][i] = 0;
		}
		for(int i=0; i<dp.length; i++){
			dp[i][dp[0].length-1] = 1;
		}

		for(int i=dp.length-2; i>=0; i--){
			for(int j=dp[0].length-2; j>=0; j--){
				int inc = 0;
				if(s.charAt(i) == t.charAt(j)){
					inc = dp[i+1][j+1];
				}
				int exc = dp[i+1][j];

				dp[i][j] = inc + exc;
			}
		}
		return dp[0][0];
	}


	// top down dp
	public static int func(String s, String t, int i, int j, int[][] dp){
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



	// s-- coin and i , t--amount and j
	public static int numDistinct(String s, String t, int i, int j) {
		if(j==t.length()) {
			return 1;
		}
		if(i==s.length()) {
			return 0;
		}

		int inc = 0;
		int exc = 0;
		if (s.charAt(i) == t.charAt(j)) {
			inc = numDistinct(s, t, i + 1, j + 1);
		}
		exc = numDistinct(s, t, i + 1, j);
		return inc + exc;
	}

}
