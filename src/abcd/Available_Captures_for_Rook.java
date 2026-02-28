package abcd;

public class Available_Captures_for_Rook {
    public static void main(String[] args) {

    }

    public int numRookCaptures(char[][] board) {
        int row=0, col=0;
        for(int i=0; i<board.length; i++){
            for(int j=0; j<board[0].length; j++){
                if(board[i][j] == 'R'){
                    row = i;
                    col = j;
                    break;
                }
            }
        }

        int ans = 0;
        for(int i=(row-1); i>=0; i--){
            if(board[i][col] == 'p'){
                ans++;
                break;
            }
            if(board[i][col] == 'B'){
                break;
            }
        }
        for(int i=(row+1); i<board.length; i++){
            if(board[i][col] == 'p'){
                ans++;
                break;
            }
            if(board[i][col] == 'B'){
                break;
            }
        }

        for(int i=(col-1); i>=0; i--){
            if(board[row][i] == 'p'){
                ans++;
                break;
            }
            if(board[row][i] == 'B'){
                break;
            }
        }
        for(int i=(col+1); i<board[0].length; i++){
            if(board[row][i] == 'p'){
                ans++;
                break;
            }
            if(board[row][i] == 'B'){
                break;
            }
        }

        return ans;
    }
}
