package _apnaClg;

public class Flood_Fill {
    public static void main(String[] args) {

    }

    class Solution {
        public int[][] floodFill(int[][] image, int sr, int sc, int color) {
            int co = image[sr][sc];
            if (co != color) {
                func(image, sr, sc, image[sr][sc], color);
            }
            return image;
        }

        public void func(int [][] arr, int cr, int cc, int color, int newcolor){
            if(cr<0 || cr>=arr.length || cc<0 || cc>=arr[0].length){
                return;
            }

            if(arr[cr][cc]==color){
                arr[cr][cc] = newcolor;

                func(arr, cr+1, cc, color, newcolor);
                func(arr, cr-1, cc, color, newcolor);
                func(arr, cr, cc+1, color, newcolor);
                func(arr, cr, cc-1, color, newcolor);
            }
        }
    }
}
