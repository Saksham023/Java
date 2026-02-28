package abcd;

import java.util.HashSet;

public class Magic_Squares_In_Grid {
    public static void main(String[] args) {

    }

    public int numMagicSquaresInside(int[][] grid) {
        int count = 0;
        for(int i=0; i<(grid.length)-2; i++){
            for(int j=0; j<(grid[0].length-2); j++){
                if(func(grid, i, j)){
                    count++;
                }
            }
        }
        return count;
    }

    public boolean func(int [][] arr, int row, int col){
        int [] rowsum = new int [3];
        int [] colsum = new int [3];
        HashSet<Integer> set = new HashSet<>();
        for(int i=row; i<(row+3); i++){
            int temp_sum = 0;
            for(int j=col; j<col+3; j++){
                if(set.contains(arr[i][j])){
                    return false;
                }
                if(arr[i][j] > 9 || arr[i][j] < 1){
                    return false;
                }
                set.add(arr[i][j]);
                temp_sum += arr[i][j];
            }
            rowsum[i-row] = temp_sum;
            if((i-row) > 0){
                if(rowsum[i-row] != rowsum[i-row-1]){
                    return false;
                }
            }
        }

        for(int j=col; j<(col+3); j++){
            int temp_sum = 0;
            for(int i=row; i<(row+3); i++){
                temp_sum += arr[i][j];
            }
            colsum[j-col] = temp_sum;
            if((j-col) > 0){
                if(colsum[j-col] != colsum[j-col-1]){
                    return false;
                }
            }
        }

        if(rowsum[0] != colsum[0]){
            return false;
        }

        int d1 = arr[row][col] + arr[row+1][col+1] + arr[row+2][col+2];
        int d2 = arr[row][col+2] + arr[row+1][col+1] + arr[row+2][col];

        if(d1 != d2){
            return false;
        }

        if(d1 != rowsum[0]){
            return false;
        }

        return true;
    }
}
