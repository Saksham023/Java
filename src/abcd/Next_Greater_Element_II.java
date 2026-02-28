package abcd;

import java.util.Arrays;
import java.util.Stack;

public class Next_Greater_Element_II {
    public static void main(String[] args) {

    }

    public int[] nextGreaterElements(int[] nums) {
        int [] ans = new int[nums.length];
        Arrays.fill(ans, -1);

        Stack<Integer> stack = new Stack<>();

        for(int i=0; i<(2*nums.length); i++){
            int idx = i%nums.length;

            while (!stack.isEmpty() && nums[idx] > nums[stack.peek()]){
                int temp = stack.pop();
                ans[temp] = nums[idx];
            }

            stack.add(idx);
        }

        return ans;
    }
}
