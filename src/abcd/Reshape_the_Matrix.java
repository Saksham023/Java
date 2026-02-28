package abcd;

public class Reshape_the_Matrix {
    public static void main(String[] args) {

    }

    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int row = mat.length;
        int col = mat[0].length;

        if((row*col) != (r*c)){
            return mat;
        }
        else{
            int [][] ans = new int[r][c];
            int rt=0, ct=0;
            for(int i=0; i<row; i++){
                for(int j=0; j<col; j++){
                    ans[rt][ct] = mat[i][j];
                    ct++;
                    if(ct == c){
                        ct = 0;
                        rt++;
                    }
                }
            }
            return ans;
        }
    }
}
