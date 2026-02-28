package abcd;

import java.util.HashMap;
import java.util.List;

public class Brick_Wall {
    public static void main(String[] args) {

    }

    public int leastBricks(List<List<Integer>> wall) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        for(List<Integer> l1 : wall){
            int idx = 0;
            for(int n : l1){
                idx += n;
                map.put(idx, map.getOrDefault(idx, 0) + 1);
            }
            sum = idx;
            map.remove(idx);
        }
//        System.out.println(map);
        int ans = 0;
        for(int n : map.keySet()){
            ans = Math.max(ans, map.get(n));
        }
        return wall.size()-ans;
    }
}
