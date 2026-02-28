package abcd;

import java.util.HashSet;

public class Valid_Sudoku {
    public static void main(String[] args) {

    }

    public boolean isValidSudoku(char[][] board) {
        HashSet<Character> set = new HashSet<>();

        for(int i=0; i<board.length; i++){
            set.clear();
            for(int j=0; j<board[0].length; j++){
                if(board[i][j] != '.'){
                    if(set.contains(board[i][j])){
                        return false;
                    }
                    set.add(board[i][j]);
                }
            }
        }

        for(int j=0; j<board[0].length; j++){
            set.clear();
            for(int i=0; i<board.length; i++){
                if(board[i][j] != '.'){
                    if(set.contains(board[i][j])){
                        return false;
                    }
                    set.add(board[i][j]);
                }
            }
        }
        for(int r=0; r<9; r+=3){
            for(int c=0; c<9; c+=3){
                set.clear();
                for(int i=r; i<(r+3); i++){
                    for(int j=c; j<(c+3); j++){
                        if(board[i][j] != '.'){
                            if(set.contains(board[i][j])){
                                return false;
                            }
                            set.add(board[i][j]);
                        }
                    }
                }
            }
        }
        return true;
    }
}
