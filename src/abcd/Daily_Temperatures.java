package abcd;

import java.util.Stack;

public class Daily_Temperatures {
    public static void main(String[] args) {

    }

    public int[] dailyTemperatures(int[] arr) {
        Stack<Integer> stack = new Stack<>();
        int [] ans = new int[arr.length];

        for(int i=0; i<arr.length; i++){
            while (!stack.isEmpty() && arr[stack.peek()] < arr[i]){
                int idx = stack.pop();
                ans[idx] = (i-idx);
            }

            stack.push(i);
        }

        return ans;
    }
}
