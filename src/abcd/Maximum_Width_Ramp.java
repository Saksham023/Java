package abcd;

public class Maximum_Width_Ramp {
    public static void main(String[] args) {

    }

    public int maxWidthRamp(int[] nums) {
//        int s = 0;
//        int e = nums.length-1;
        int ans = 0;

        for(int e = nums.length-1; e>=ans; e--){
            for(int s = 0; s < e; s++){
                if(nums[s] <= nums[e]){
                    ans = Math.max(ans, (e-s));
                    break;
                }
            }
        }
        return ans;
    }
}
