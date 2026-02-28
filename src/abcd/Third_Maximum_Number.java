package abcd;

import java.util.Arrays;

public class Third_Maximum_Number {
    public static void main(String[] args) {

    }

    public int thirdMax(int[] nums) {
        Arrays.sort(nums);
        int i = nums.length-1;
        int ans = 0;
        int count = 0;
        while(i>=0){
            if(count == 3){
                break;
            }
            if(i>0 && nums[i] == nums[i-1]){
            }
            else{
                ans = i;
                count++;
                System.out.println(i);
            }
            i--;
        }
        if(count == 3){
            System.out.println(ans);
            return nums[ans];
        }
        return nums[nums.length-1];
    }
}
