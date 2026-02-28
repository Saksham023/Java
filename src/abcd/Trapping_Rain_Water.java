package abcd;

public class Trapping_Rain_Water {
    public static void main(String[] args) {

    }

    class Solution {
        public int trap(int[] height) {
            int [] left = new int[height.length];
            int [] right = new int[height.length];

            for(int i=1; i<height.length-1; i++){
                left[i] = Math.max(height[i-1], left[i-1]);
            }
            for(int i=(height.length-2); i>0; i--){
                right[i] = Math.max(height[i+1], right[i+1]);
            }

            int ans = 0;

            for(int i=1; i<height.length-1; i++){
                int temp = Math.min(left[i], right[i]) - height[i];
                if(temp > 0){
                    ans += temp;
                }
            }

            return ans;
        }
    }
}
