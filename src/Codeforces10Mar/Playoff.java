package Codeforces10Mar;

import java.util.Scanner;

public class Playoff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i=0; i<t; i++){
            int n = sc.nextInt();
            int ans = (int) (Math.pow(2,n)-1);
            System.out.println(ans);
        }
    }
}
