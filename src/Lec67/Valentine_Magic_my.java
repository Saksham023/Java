package Lec67;

import java.util.Arrays;
import java.util.Scanner;

public class Valentine_Magic_my {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        int [] boys = new int[n];
        int [] girls = new int[m];

        for(int i=0; i<n; i++){
            boys[i] = sc.nextInt();
        }
        for(int i=0; i<m; i++){
            girls[i] = sc.nextInt();
        }
        Arrays.sort(boys);
        Arrays.sort(girls);

        int [][] dp = new int[boys.length][girls.length];
        for(int [] a : dp){
            Arrays.fill(a, -1);
        }

        System.out.println(func(boys, girls, 0, 0, dp));

    }

    public static int func(int [] boys, int [] girls, int i, int j, int [][] dp){
        if(i==boys.length){
            return 0;
        }
        if(j==girls.length){
            return 10000000;
        }

        if(dp[i][j] != -1){
            return dp[i][j];
        }

        int pair = Math.abs(boys[i] - girls[j]) + func(boys, girls, i+1, j+1, dp);
        int dont_pair = func(boys, girls, i, j+1, dp);

        return dp[i][j] = Math.min(pair, dont_pair);
    }


}
