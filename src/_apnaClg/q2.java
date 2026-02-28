package _apnaClg;

public class q2 {
    public static void main(String[] args) {

    }

    public static void func(int [][] arr, int cr, int cc, int dis, boolean [][] visited, int k){
        if(cr<0 || cc<0 || cr>=arr.length || cr>=arr[0].length || visited[cr][cc] || dis>k){
            return;
        }

        int [] r = {-1,0,0,1};
        int [] c = {0,-1,1,0};
        arr[cr][cc]++;
        visited[cr][cc] = true;
        for(int i=0; i<4; i++){
            func(arr, cr+r[i],cc+c[i], dis+1, visited, k);
        }
        visited[cr][cc] = false;
    }
}
