package abcd;

public class Sudoku_Solver {
    public static void main(String[] args) {

    }

    class Solution {
        char [][] ans;
        boolean done = false;

        public void solveSudoku(char[][] board) {
            ans = new char[9][9];
            func(board, 0,0);
            board = ans;
        }

        public void func(char[][] board, int row, int col){
            System.out.println(row+"  "+col);
            if(col==9){
                row++;
                col=0;
            }

            if(row==9){
                for(int i=0; i<9; i++){
                    for(int j=0; j<9; j++){
                        ans[i][j] = board[i][j];
                    }
                }
                done = true;
                return;
            }

            if(board[row][col]!='.'){
                func(board, row, col+1);
            }
            else{
                for(int i=1; i<=9; i++){
                    if(isPosiible(board, row, col, i)){
                        board[row][col] = (char) ('0'+ i);
                        func(board, row, col+1);
//                        if(done){
//                            return;
//                        }
                        board[row][col] = '.';
                        if(done){
                            return;
                        }
                    }
                }
            }
        }




        public boolean isPosiible(char [][] board, int row, int col, int val){

            char com = (char)(val+'0');
            int r=0;
            while (r<9){
                if(board[r][col]==com){
                    return false;
                }
                r++;
            }

            int c=0;
            r=row;
            while (c<9){
                if(board[row][c]==com){
                    return false;
                }
                c++;
            }

            r = row - (row%3);
            c = col - (col%3);
            for(int ro=r; ro<(r+3); ro++){
                for(int co=c; co<(c+3); co++){
                    if(board[ro][co] == com){
                        return false;
                    }
                }
            }

            return true;
        }
    }
}
