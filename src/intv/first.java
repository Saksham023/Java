package intv;

import java.util.HashMap;

public class first {
    public static void main(String[] args) {
        int [] arr = {2,2};
        System.out.println(func(arr));
    }

    public static int func(int [] arr){
        HashMap<Integer, Integer> map = new HashMap<>();
        int ans = 0;
        for(int i=0; i<arr.length; i++){
            int n = arr[i];
            if(map.containsKey(n)){
                ans += map.get(n);
                map.put(n, map.get(n)+1);
            }
            else{
                map.put(n, 1);
            }
        }

        return ans;
    }
}
