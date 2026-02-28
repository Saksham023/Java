package Hackathon2;

import java.util.Scanner;

public class fifth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int z = 0; z<t; z++){
            int n = sc.nextInt();
            int a = sc.nextInt();
            int d = sc.nextInt();
            int ans = n*((2*a) + (n-1)*d);
            System.out.println(ans/2);
        }
    }
}