package abcd;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

public class First_Missing_Positive {
    public static void main(String[] args) {

    }

    class Solution {
        public int firstMissingPositive(int[] nums) {
            HashSet<Integer> map = new HashSet<>();
            for(int i=0; i<nums.length; i++){
                map.add(nums[i]);
            }

            for(int i=1; i<=(nums.length+1); i++){
                if(!map.contains(i)){
                    return i;
                }
            }

            return -1;
        }
    }




//    class Solution {
//        public int firstMissingPositive(int[] nums) {
//            ArrayList<Integer> arr = new ArrayList<>();
//            for(int i=0; i<nums.length; i++){
//                arr.add(nums[i]);
//            }
//
//            int i = 1;
//            while (true){
//                if(!arr.contains(i)){
//                    return i;
//                }
//                i++;
//            }
//        }
//    }
}
