package abcd;

import java.util.Stack;

public class Sliding_Window_Maximum {
    public static void main(String[] args) {

    }

    class Solution {
        public int[] maxSlidingWindow(int[] nums, int k) {
            int [] ans = new int[nums.length-k+1];

            Stack<Integer> stack = new Stack<>();
            int [] nge = new int[nums.length];
            stack.push(0);

            for(int i=1; i<nums.length; i++){
                while (!stack.isEmpty() && nums[stack.peek()] < nums[i]){
                    int idx = stack.pop();
                    nge[idx] = i;
                }
                stack.push(i);
            }

            while (!stack.isEmpty()){
                int idx = stack.pop();
                nge[idx] = nums.length;
            }

            int j=0;
            for(int i=0; i<ans.length; i++){
                // j sjould always be at same or ahead position
                // if we make j=i whithour if statement
                // then also we get correct ans
                // but it will take more time
                if(j<i){
                    j=i;
                }

                while (nge[j] < (i+k)){
                    j = nge[j];
                }
                ans[i] = nums[j];
            }

            return ans;

        }
    }











    // brute force TLE
//    class Solution {
//        public int[] maxSlidingWindow(int[] nums, int k) {
//            int [] ans = new int[nums.length-k+1];
//
//            for(int i=0; i<nums.length-k+1; i++){
//                int idx = i+k-1;
//                int temp = max_num(nums, i, idx);
//                ans[i] = temp;
//            }
//
//            return ans;
//        }
//
//        public int max_num(int [] arr, int i, int j){
//            int ans = Integer.MIN_VALUE;
//            for(int idx=i; idx<=j; idx++){
//                ans = Math.max(ans, arr[idx]);
//            }
//
//            return ans;
//        }
//    }
}
