package LVLUP.Lec1;

public class Kth_Smallest_Product_of_Two_Sorted_Arrays {
    public static void main(String[] args) {

    }

    public long kthSmallestProduct(int[] nums1, int[] nums2, long k) {
        long lo = -10000000000L;
        long hi = 10000000000L;
        long ans = 0;

        while(lo <= hi){
            long mid = (lo+hi)/2;

            if(func(nums1, nums2, mid) >= k){
                ans = mid;
                hi = mid-1;
            }
            else{
                lo = mid+1;
            }
        }

        return ans;
    }


    private long func(int[] nums1, int[] nums2, long dot_pdt) {
        long ans = 0;

        for(int ei : nums1){
            if(nums1[ei] >= 0){
                int lo = 0;
                int hi = nums2.length-1;
                long count = 0;
                while(lo <= hi){
                    int mid = (lo+hi)/2;

                    if((long) ei * nums2[mid] <= dot_pdt){
                        count = mid+1;
                        lo = mid+1;
                    }
                    else{
                        hi = mid-1;
                    }
                }

                ans += count;
            }

            else{
                int lo = 0;
                int hi = nums2.length - 1;
                long count = 0;
                while (lo <= hi){
                    int mid = (lo+hi)/2;

                    if((long) ei * nums2[mid] <= dot_pdt){
                        count = nums2.length-mid;
                        hi = mid-1;
                    }
                    else{
                        lo = mid+1;
                    }
                }
                ans += count;
            }
        }

        return ans;
    }


}
