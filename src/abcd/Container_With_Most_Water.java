package abcd;

public class Container_With_Most_Water {

    class Solution {
        public int maxArea(int[] arr) {
            int left = 0;
            int right = arr.length-1;
            int ans = 0;

            while(left != right){
                if(arr[left] < arr[right]){
                    ans = Math.max(ans, arr[left]*(right-left));
                    left++;
                }
                else{
                    ans = Math.max(ans, arr[right]*(right-left));
                    right--;
                }
            }

            return ans;
        }
    }


    // TLE
//    class Solution {
//        public int maxArea(int[] arr) {
//            int ans = -1;
//            for(int i=0; i<arr.length-1; i++){
//                for(int j=i+1; j<arr.length; j++){
//                    int ht = Math.min(arr[i], arr[j]);
//                    int wd = (j-i);
//                    int temp = ht*wd;
//                    ans = Math.max(ans, temp);
//                }
//            }
//            return ans;
//        }
//    }
}
