package abcd;

import java.util.ArrayList;
import java.util.List;

public class Spiral_Matrix {
    public static void main(String[] args) {

    }

    public List<Integer> spiralOrder(int[][] matrix) {
        int sr=0, sc=0, er=matrix.length-1, ec=matrix[0].length-1;
        List<Integer> list = new ArrayList<>();

        while(sr<=er && sc<=ec){
            for(int i=sc; i<=ec && sr<=er && sc<=ec; i++){
                list.add(matrix[sr][i]);
            }
            sr++;

            for(int i=sr; i<=er && sr<=er && sc<=ec; i++){
                list.add(matrix[i][ec]);
            }
            ec--;

            for(int i=ec; i>=sc && sr<=er && sc<=ec; i--){
                list.add(matrix[er][i]);
            }
            er--;

            for(int i=er; i>=sr && sr<=er && sc<=ec; i--){
                list.add(matrix[i][sc]);
            }
            sc++;
        }

        return list;
    }
}
