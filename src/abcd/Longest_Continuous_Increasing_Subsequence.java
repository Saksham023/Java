package abcd;

public class Longest_Continuous_Increasing_Subsequence {
    public static void main(String[] args) {

    }

    public int findLengthOfLCIS(int[] nums) {
        int ans = Integer.MIN_VALUE;
        int temp = 0;
        for(int i=0; i<nums.length-1; i++){
            if(nums[i] < nums[i+1]){
                temp++;
            }
            else{
                ans = Math.max(ans, temp);
                temp=0;
            }
        }
        ans = Math.max(ans, temp);
        return ans+1;
    }
}
