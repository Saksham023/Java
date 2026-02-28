package abcd;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Minimum_Path_Sum {
    public static void main(String[] args) {

    }

    public int minPathSum(int[][] grid) {
        List<Integer> list = new ArrayList<>();
        func(grid, 0, 0, 0, list);
        return Collections.min(list);
    }

    public void func(int [][] arr, int cr, int cc, int sum, List<Integer> list){
        if(cr == (arr.length-1) && cc == (arr[0].length-1)){
            list.add(sum+arr[cr][cc]);
        }
        if(cr>=arr.length || cc>= arr[0].length){
            return;
        }
        func(arr, cr+1, cc, sum + arr[cr][cc], list);
        func(arr, cr, cc+1, sum + arr[cr][cc], list);
    }
}
