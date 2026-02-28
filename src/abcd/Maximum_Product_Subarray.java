package abcd;

public class Maximum_Product_Subarray {
    class Solution {
        public int maxProduct(int[] nums) {
            int ans = Integer.MIN_VALUE;
            int pdt = 1;
            for(int i=0; i<nums.length; i++){
                pdt *= nums[i];
                ans = Math.max(ans, pdt);
                if(pdt==0){
                    pdt = 1;
                }
            }

            pdt = 1;
            for(int i = nums.length-1; i>=0; i--){
                pdt *= nums[i];
                ans = Math.max(ans, pdt);
                if(pdt==0){
                    pdt = 1;
                }
            }

            return ans;
        }
    }



//    class Solution {
//        public int maxProduct(int[] nums) {
//            int nega = 0;
//            boolean zero_pre = false;
//            int pro = 1;
//            int max_nega = Integer.MIN_VALUE;
//            int zero_loc = -1;
//            for(int i=0; i<nums.length; i++){
//                pro *= nums[i];
//                if(nums[i] < 0){
//                    nega++;
//                    max_nega = Math.max(nums[i], max_nega);
//                }
//                if(nums[i] == 0){
//                    zero_pre = true;
//                    zero_loc = i;
//                }
//            }
//            System.out.println(nega);
//            System.out.println(zero_pre);
//            if(!zero_pre && nega%2==0){
//                return pro;
//            }
//
//            if(!zero_pre && nega%2==1){
//                return (pro%max_nega);
//            }
//
//            if(zero_pre){
//                int [] arr1 = new int[zero_loc];
//                for(int i=0; i<zero_loc; i++){
//                    arr1[i] = nums[i];
//                }
//                int [] arr2 = new int[nums.length - zero_loc-1];
//                for(int i=zero_loc+1; i<nums.length; i++){
//                    arr2[i] = nums[i];
//                }
//                int left = maxProduct(arr1);
//                int right = maxProduct(arr2);
//                return Math.max(0, Math.max(left, right));
//            }
//            return 0;
//        }
//    }
}
