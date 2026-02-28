package abcd;

import java.util.Arrays;

public class Squares_of_a_Sorted_Array {
    public static void main(String[] args) {

    }

    public int[] sortedSquares(int[] nums) {
        int si = 0;
        int ei = nums.length-1;
        int [] arr = new int[nums.length];
        int idx = nums.length-1;
        while(si<=ei){
            if(Math.abs(nums[si]) > Math.abs(nums[ei])){
                arr[idx] = nums[si]*nums[si];
                idx--;
                si++;
            }
            else{
                arr[idx] = nums[ei]*nums[ei];
                idx--;
                ei--;
            }
        }
        return arr;
    }

//    public int[] sortedSquares(int[] nums) {
//        for(int i=0; i<nums.length; i++){
//            nums[i] = nums[i]*nums[i];
//        }
//        Arrays.sort(nums);;
//        return nums;
//    }
}
