package abcd;

import java.util.LinkedList;

public class As_Far_from_Land_as_Possible {
    public static void main(String[] args) {

    }

    public int maxDistance(int[][] grid) {
        int n = grid.length;
        LinkedList<Pair> q = new LinkedList<>();
        boolean [][] visited = new boolean[grid.length][grid[0].length];

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] == 1){
                    visited[i][j] = true;
                    Pair p = new Pair(i,j);
                    q.add(p);
                }
            }
        }

        int ans = -1;

        int [][] moves = {{1,0},{-1,0},{0,1},{0,-1}};
        while (!q.isEmpty()){
            Pair temp = q.remove();
//            visited[temp.x][temp.y] = true;

            ans = Math.max(ans, grid[temp.x][temp.y] - 1);

            for(int i=0; i<moves.length; i++){
                int xm = moves[i][0];
                int ym = moves[i][1];

                int fi_x = temp.x + xm;
                int fi_y = temp.y + ym;

                if(fi_x<0 || fi_x>=grid.length || fi_y<0 || fi_y>=grid[0].length || visited[fi_x][fi_y]){

                }
                else{
                    Pair ppp = new Pair(fi_x, fi_y);
                    q.add(ppp);
                    grid[fi_x][fi_y] = grid[temp.x][temp.y] + 1;
                    visited[fi_x][fi_y] = true;
                }

            }
        }

        return ans == 0 ? -1 : ans;

    }

    public class Pair{
        int x;
        int y;

        public Pair(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
}
