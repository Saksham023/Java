package abcd;

import java.util.PriorityQueue;

public class Binary_Subarrays_With_Sum {
    public static void main(String[] args) {

    }

    public int numSubarraysWithSum(int[] nums, int goal) {
        ans = 0;
        for(int i=0; i<nums.length; i++){
            func(nums, goal, i, "",i);
        }
        return ans;
    }

    int ans;

    public void func(int [] arr, int target, int idx, String str, int start){
        if(target == 0 && idx!=start){
            System.out.println(idx);
            System.out.println(str);
            ans++;
        }
        if(idx == arr.length){
            return;
        }

        if(arr[idx] <= target){
            func(arr, target-arr[idx], idx+1, str+arr[idx], start);
        }
    }
}
