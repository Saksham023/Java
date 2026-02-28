package abcd;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;

public class _132_Pattern {
    public void main(String[] args) {
        func(new int[]{1, 12, 3, 2, 5,1,50});
    }

    public int func(int [] arr){
        Arrays.sort(arr);

        ArrayList<Integer> prev = new ArrayList<>();
        ArrayList<Integer> curr = new ArrayList<>();

        for(int a : arr){
            curr.add(a);
        }

        while(curr.size() != prev.size()){
            prev = curr;
            curr = new ArrayList<>();
            for(int i=0; i<prev.size()-2; i++){
                if(prev.get(i) > prev.get(i+1) + prev.get(i+2)){
                    curr.add(prev.get(i));
                }
            }
        }

        System.out.println(curr);

        return 0;
    }


//    public boolean find132pattern(int[] nums) {
//        int [] minarray = new int[nums.length];
//        minarray[0] = nums[0];
//        for(int i=1; i<nums.length; i++){
//            minarray[i] = Math.min(minarray[i-1], nums[i]);
//        }
//
//        Stack<Integer> stack=new Stack<>();
//
//        for(int i=(nums.length-1); i>=0; i--){
//            if(nums[i] > minarray[i]){
//                while(!stack.isEmpty() && stack.peek() <= minarray[i]){
//                    stack.pop();
//                }
//
//                if(!stack.isEmpty() && stack.peek() < nums[i]){
//                    return true;
//                }
//
//                stack.add(nums[i]);
//            }
//        }
//        return false;
//    }
}
