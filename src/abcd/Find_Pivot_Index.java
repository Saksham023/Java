package abcd;

public class Find_Pivot_Index {
    public static void main(String[] args) {

    }

    public int pivotIndex(int[] nums) {
        int sum = 0;
        for(int i : nums){
            sum += i;
        }
        int left = 0;
        for(int i=0; i<nums.length; i++){
            int right = sum - left - nums[i];
            if(right == left){
                return i;
            }
            left += nums[i];
        }
        return -1;
    }
}
