package Lec67;

import java.util.Arrays;

public class Dot_Prodouct_OfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr1 = { -5, -1 };
		int[] arr2 = { -3, 5 };
		int[][] dp = new int[arr1.length][arr2.length];
		for (int[] a : dp) {
			Arrays.fill(a, -100000000);
		}
		System.out.println(maxDotProduct(arr1, arr2, 0, 0,dp));

	}

	public static int maxDotProduct(int[] arr1, int[] arr2, int i, int j, int [][]dp) {

		if (i == arr1.length || j == arr2.length) {
			return -1000000;
		}
		if(dp[i][j]!=-100000000) {
			return dp[i][j];
		}

		int dotproduct = arr1[i] * arr2[j] + maxDotProduct(arr1, arr2, i + 1, j + 1,dp);
		int fd = maxDotProduct(arr1, arr2, i + 1, j, dp);
		int sd = maxDotProduct(arr1, arr2, i, j + 1, dp);

		return dp[i][j]=Math.max(arr1[i] * arr2[j], Math.max(fd, Math.max(sd, dotproduct)));
	}

	public static int func(int [] arr1, int [] arr2){
		int [][] dp = new int[arr1.length][arr2.length];

		for(int i=arr1.length-1; i>=0; i--){
			for(int j=arr2.length-1; j>=0; j--){
				int a = arr1[i] * arr2[j];
				if((i+1) == arr1.length && (j+1) == arr2.length){
					int b = a;
					int c = -100000000;
					int d = -100000000;
					dp[i][j] = Math.max(Math.max(a, b), Math.max(c, d));
				}
				else if((i+1) == arr1.length){
					int b = a;
					int c = -100000000;
					int d = dp[i][j+1];
					dp[i][j] = Math.max(Math.max(a, b), Math.max(c, d));
				}
				else if((j+1) == arr2.length){
					int b = a;
					int c = dp[i+1][j];
					int d = -100000000;
					dp[i][j] = Math.max(Math.max(a, b), Math.max(c, d));
				}
				else{
					int b = a + dp[i+1][j+1];
					int c = dp[i+1][j];
					int d = dp[i][j+1];
					dp[i][j] = Math.max(Math.max(a, b), Math.max(c, d));
				}
			}
		}

		return dp[0][0];
	}



//	public static int maxDotProduct(int[] arr1, int[] arr2, int i, int j, boolean istaken,int [][]dp) {
//
//		if (i == arr1.length || j == arr2.length) {
//			if (istaken) {
//				return 0;
//			}
//			else {
//				return -1000000;
//			}
//		}
//		if(dp[i][j]!=-100000000) {
//			return dp[i][j];
//		}
//
//
//		int dotproduct = arr1[i] * arr2[j] + maxDotProduct(arr1, arr2, i + 1, j + 1, true,dp);
//		int fd = maxDotProduct(arr1, arr2, i + 1, j, false,dp);
//		int sd = maxDotProduct(arr1, arr2, i, j + 1, false,dp);
//
//		return dp[i][j]=Math.max(arr1[i] * arr2[j], Math.max(fd, Math.max(sd, dotproduct)));
//
//	}

}
