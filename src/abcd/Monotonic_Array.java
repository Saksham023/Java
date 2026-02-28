package abcd;

public class Monotonic_Array {
    public static void main(String[] args) {

    }

    public boolean isMonotonic(int[] nums) {
        if(nums.length == 1 || nums.length == 2){
            return true;
        }
        int i = 1;
        while(i<nums.length &&  nums[i] == nums[0]){
            i++;
        }
        if(i == nums.length || i == nums.length-1){
            return true;
        }
        int temp = nums[i] - nums[0];
        boolean inc;
        inc = temp > 0;
//        if(temp > 0){
//            inc = true;
//        }
//        else{
//            inc = false;
//        }
        for(int j = i; j<(nums.length-1); j++){
            if(inc){
                if(nums[j] > nums[j+1]){
                    return false;
                }
            }
            else{
                if(nums[j] < nums[j+1]){
                    return false;
                }
            }
        }
        return true;
    }
}
