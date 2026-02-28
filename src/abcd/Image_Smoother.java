package abcd;

public class Image_Smoother {
    public static void main(String[] args) {

    }

    public int[][] imageSmoother(int[][] img) {
        int [][] ans = new int[img.length][img[0].length];
        for(int i=0; i<img.length; i++){
            for(int j=0; j<img[0].length; j++){
                ans[i][j] = smooth(img, i, j);
            }
        }
        return ans;
    }

    public int smooth(int [][] arr, int row, int col){
        int [] r = {-1,0,1};
        int [] c = {-1,0,1};
        int ans = 0;
        int count = 0;
        for(int i=0; i<r.length; i++){
            for(int j=0; j<c.length; j++){
                int ro = row + r[i];
                int co = col + r[j];
                if(ro<0 || ro>=arr.length || co<0 || co>=arr[0].length){
                    continue;
                }
                ans += arr[ro][co];
                count++;
            }
        }
        return ans/count;
    }
}
