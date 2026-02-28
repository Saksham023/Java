package hackathon;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class second {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        seive(n*n);
        int [][] board = new int[n][n];
        int a = 1;
        for(int i=0; i<n ;i++){
            for(int j=0; j<n; j++){
                board[i][j] = a;
                a++;
            }
        }
        String ans = "{0-0}";
        int ans1 = (func(board, 0,0,ans));
        System.out.println();
        System.out.println(ans1);
    }

    static ArrayList<Integer> pri = new ArrayList<>();

    public static void seive(int n){
        boolean [] prime = new boolean[n+1];
        Arrays.fill(prime, true);
        prime[0] = false;
        prime[1] = false;
        for(int i=2; i*i<=n; i++){
            if(prime[i]){
                for(int mul = 2; mul*i <= n; mul++){
                    prime[mul*i] = false;
                }
            }
        }
        int a =0;
        for(int i=2; i<(n+1); i++){
            if(prime[i]){
                pri.add(i);
                a++;
            }
        }
    }

    public static int func(int [][] board, int cr, int cc, String ans) {
        if (cr == board.length - 1 && cc == board.length - 1) {
            System.out.print(ans+" ");
            return 1;
        }

        if(cc<0 || cc>= board[0].length || cr<0 || cr>=board.length || is_mine(board[cr][cc])){
            return 0;
        }
        int a = 0;

        if(is_port(board[cr][cc])){
            a+=func(board, board.length-1, board.length-1, ans + "P{" + (board.length-1) + "-" + (board.length-1) + "}");
        }

        a+=func(board, cr + 2, cc + 1, ans + "K{" + (cr + 2) + "-" + (cc + 1) + "}");
        a+=func(board, cr + 1, cc + 2, ans + "K{" + (cr + 1) + "-" + (cc + 2) + "}");
        if (cr == 0) {
            for (int i = 1; i < (board.length - cc); i++) {
                a+=func(board, cr, cc + i, ans + "R{" + (cr) + "-" + (cc + i) + "}");
            }
            for (int i = 1; i < board.length; i++) {
                a+=func(board, cr + i, cc, ans + "R{" + (cr + i) + "-" + cc + "}");
            }
        }

        if (cc == 0 && cr!=0) {
            for (int i = 1; i < board.length; i++) {
                a+=func(board, cr, cc + i, ans + "R{" + (cr) + "-" + (cc + i) + "}");
            }
            for (int i = 1; i < (board.length - cr); i++) {
                a+=func(board, cr + i, cc, ans + "R{" + (cr + i) + "-" + (cc) + "}");
            }
        }

        if (cr == board.length - 1 && cc!=0) {
            for (int i = 1; i < (board.length - cc); i++) {
                a+=func(board, cr, cc + i, ans + "R{" + (cr) + "-" + (cc + i) + "}");
            }
        }

        if (cc == board.length - 1 && cr!=0) {
            for (int i = 1; i < (board.length - cr); i++) {
                a+= func(board, cr + i, cc, ans + "R{" + (cr + i) + "-" + (cc) + "}");
            }
        }
        if (cr == cc) {
            for (int i = 1; i < (board.length - cc); i++) {
                a+= func(board, cr + i, cc + i, ans + "B{" + (cr + i) + "-" + (cc + i) + "}");
            }
        }
        return a;
    }

    public static boolean is_mine(int n){
        int idx = pri.indexOf(n);
        if(idx==-1){
            return false;
        }
        if(idx%2 == 0){
            return true;
        }
        return false;
    }

    public static boolean is_port(int n){
        int idx = pri.indexOf(n);
        if(idx==-1){
            return false;
        }
        if(idx%2 == 1){
            return true;
        }
        return false;
    }
}
