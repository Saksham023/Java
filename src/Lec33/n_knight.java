package Lec33;

import java.util.*;

public class n_knight { 
    public static void main(String[] args) throws Exception { 
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean [][] board = new boolean[n][n];
        int an = knight(board, 0, 0, 0, n);
        System.out.println();
        System.out.println(an);
    }

    public static int knight(boolean [][] board, int row, int col, int placed, int n){
        if(placed == n){
            display(board);
            System.out.print(" ");
            return 1;
        }
        if(col==board.length){
            row++;
            col=0;
        }
        if(row==board.length){
            return 0;
        }
        int a = 0;
        for(int i=col; i<board.length; i++){
            if(is_possible(board, row, i)){
                board[row][i] = true;
                a+=knight(board, row, i+1, placed+1, n);
                board[row][i] = false;
            }
        }
        for(int i=(row+1); i<board.length; i++){
            for(int j=0; j<board.length; j++){
                if(is_possible(board, i, j)){
                    board[i][j] = true;
                    a+=knight(board, i, j+1, placed+1, n);
                    board[i][j] = false;
                }
            }
        }
        return a;
    }

    public static boolean is_possible(boolean [][] board, int row, int col){
        if(row>=2 && col<board.length-1 && board[row-2][col+1]){
            return false;
        }
        if(row>=1 && col<board.length-2 && board[row-1][col+2]){
            return false;
        }
        if(row>=1 && col>=2 && board[row-1][col-2]){
            return false;
        }
        if(row>=2 && col>=1 && board[row-2][col-1]){
            return false;
        }
        return true;
    }

    public static void display(boolean [][] ans){
        for(int i=0; i<ans.length; i++){
            for(int j=0; j<ans[0].length; j++){
                if(ans[i][j]){
                    System.out.print("{"+i+"-"+j+"} ");
                }
            }
        }
    }
}