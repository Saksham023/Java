package abcd;

import java.util.HashMap;

public class Contiguous_Array {
    public static void main(String[] args) {

    }

    public int findMaxLength(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int count = 0;
        int ans = 0;
        map.put(0, -1);

        for(int i=0; i<nums.length; i++){
            if(nums[i] == 1){
                count += 1;
            }
            else{
                count -= 1;
            }

            if(map.containsKey(count)){
                ans = Math.max(ans, i-map.get(count));
            }
            else{
                map.put(count, i);
            }
        }

        return ans;
    }
}
