package abcd;

import java.util.ArrayList;
import java.util.List;

public class Binary_Prefix_Divisible_By_5 {
    public static void main(String[] args) {

    }

    public List<Boolean> prefixesDivBy5(int[] nums) {
        List<Boolean> list = new ArrayList<>();
        for(int i=0; i<nums.length; i++){
            long temp = func(nums, i);
            if(i==nums.length-4 || i==nums.length-5 || i==nums.length-6){
                System.out.println(temp);
            }
            list.add(temp%5 == 0);
        }
        return list;
    }

    public long func(int [] arr, int idx){
        int pow = idx;
        long ans= 0;

        for(int i=0; i<=idx; i++){
            if(arr[i] == 1){
                ans += (long)Math.pow(2, pow);
            }
            pow--;
        }

        return ans;
    }
}
