package Hackathon2;

import java.util.*;
public class test {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int T=sc.nextInt();
        while(T-->0){
            int N=sc.nextInt();  int A=sc.nextInt(); int D=sc.nextInt();

            System.out.println(Cookies_Piles(N,A,D));
        }
    }
    public static int Cookies_Piles(int N,int A ,int D){
        while(N-->0){
            A+=D;
        }
        return A;
    }
}