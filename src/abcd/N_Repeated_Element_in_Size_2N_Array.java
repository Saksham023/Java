package abcd;

import java.util.HashMap;

public class N_Repeated_Element_in_Size_2N_Array {
    public static void main(String[] args) {

    }

    public int repeatedNTimes(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        int n = nums.length/2;

        for(int num : map.keySet()){
            if(map.get(num) == n){
                return num;
            }
        }

        return -1;
    }
}
