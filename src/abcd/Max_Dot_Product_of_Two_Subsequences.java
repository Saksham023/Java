package abcd;

import java.util.Arrays;

public class Max_Dot_Product_of_Two_Subsequences {
    public static void main(String[] args) {

    }

    public int maxDotProduct(int[] nums1, int[] nums2) {
        int [][] dp = new int[nums1.length][nums2.length];
        for(int [] a : dp){
            Arrays.fill(a, -100000000);
        }

        return func_DP(nums1, nums2, 0, 0, false, dp);
    }

    public int func_DP(int [] nums1, int [] nums2, int i, int j, boolean taken, int [][] dp){
        if(i== nums1.length || j== nums2.length){
            if(taken){
                return 0;
            }
            else{
                return -100000000;
            }
        }

        if(dp[i][j] != -100000000){
            return dp[i][j];
        }

        int dot_pdt = (nums1[i] * nums2[j]) + func_DP(nums1, nums2, i+1, j+1, true, dp);
        int n = func_DP(nums1, nums2, i+1, j, false, dp);
        int m = func_DP(nums1, nums2, i, j+1, false, dp);

        return dp[i][j] = Math.max(nums1[i] * nums2[j], Math.max(dot_pdt, Math.max(n, m)));

    }



    public int func(int [] nums1, int [] nums2, int i, int j, boolean taken){
        if(i== nums1.length || j== nums2.length){
            if(taken){
                return 0;
            }
            else{
                return -100000000;
            }
        }
        int dot_pdt = (nums1[i] * nums2[j]) + func(nums1, nums2, i+1, j+1, true);
        int n = func(nums1, nums2, i+1, j, false);
        int m = func(nums1, nums2, i, j+1, false);

        return Math.max(dot_pdt, Math.max(n, m));

    }
}
