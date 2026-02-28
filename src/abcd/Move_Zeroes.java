package abcd;

public class Move_Zeroes {
    public static void main(String[] args) {

    }

    public void moveZeroes(int[] nums) {
        int idx = 0;
        int count = 0;
        for(int i=0; i<nums.length; i++){
            if(nums[i] != 0){
                if(i!=idx){
                    int t = nums[i];
                    nums[i] = nums[idx];
                    nums[idx] = t;
                }
                idx++;
            }
            else{
                count++;
            }
        }
        for(int i=(nums.length-count); i<nums.length; i++){
            nums[i] = 0;
        }
    }
}
