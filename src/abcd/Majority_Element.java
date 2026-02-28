package abcd;

import java.util.Arrays;
import java.util.HashMap;

public class Majority_Element {
    public static void main(String[] args) {

    }

    public int majorityElement(int[] nums) {
        int ans = nums[0];
        int count = 1;

        for(int i=1; i<nums.length; i++){
            if(ans == nums[i]){
                count++;
            }
            else{
                count--;
                if(count == 0){
                    ans = nums[i];
                    count=1;
                }
            }
        }

        return ans;
    }


//    public int majorityElement(int[] nums) {
//        Arrays.sort(nums);
//        return nums[nums.length/2];
//    }



//    public int majorityElement(int[] nums) {
//        HashMap<Integer, Integer> map = new HashMap<>();
//        int si = (nums.length/2) + 1;
//        for(int n : nums){
//            map.put(n, map.getOrDefault(n, 0) + 1);
//            if(map.get(n) >= si){
//                return n;
//            }
//        }
//        return -1;
//    }
}
