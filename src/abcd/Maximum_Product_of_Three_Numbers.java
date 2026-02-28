package abcd;

import java.util.Arrays;

public class Maximum_Product_of_Three_Numbers {
    public static void main(String[] args) {

    }

    public int maximumProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        if(nums[n-1] == 0){
            return 0;
        }

        if(nums[n-1] < 0){
            return (nums[n-3]*nums[n-2]*nums[n-1]);
        }

        if(nums[n-1] > 0 && nums[n-2]>0 && nums[n-3]>0){
            return Math.max(nums[n-3]*nums[n-2]*nums[n-1], nums[n-1] * nums[0] * nums[1]);
        }

        if(nums[n-1] > 0 && nums[n-2]>0){
            return nums[n-1] * nums[0] * nums[1];
        }

        if(nums[n-1] > 0 && nums[n-2] <= 0){
            return (nums[n-1] * nums[0] * nums[1]);
        }

        return 0;
    }
}
