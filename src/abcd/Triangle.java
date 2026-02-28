package abcd;

import java.util.List;

public class Triangle {
    public static void main(String[] args) {

    }

    public int minimumTotal(List<List<Integer>> triangle) {
        ans = Integer.MAX_VALUE;
        func(triangle, 0,0,0);
        return ans;
    }

    int ans = 0;

    public void func(List<List<Integer>> triangle, int row, int idx, int sum){
        if(row == triangle.size()){
//            System.out.println(sum);
            if(sum < ans){
                ans = sum;
            }
            return;
        }
        if(idx == triangle.get(row).size()){
            return;
        }

        func(triangle, row+1, idx, sum+triangle.get(row).get(idx));
        func(triangle, row+1, idx+1, sum+triangle.get(row).get(idx));
    }
}
