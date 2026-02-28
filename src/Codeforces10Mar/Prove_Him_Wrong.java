package Codeforces10Mar;

import java.util.Scanner;

public class Prove_Him_Wrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            if(n > 19){
                System.out.println("NO");
            }
            else{
                System.out.println("YES");
                int a = 1;
                int count = 0;
                while(count < n){
                    System.out.print(a + " ");
                    a *= 3;
                    count++;
                }
                System.out.println();
            }
        }
    }
}