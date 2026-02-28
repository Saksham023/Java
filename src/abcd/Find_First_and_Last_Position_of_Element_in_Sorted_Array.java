package abcd;

public class Find_First_and_Last_Position_of_Element_in_Sorted_Array {
    class Solution {
        public int[] searchRange(int[] nums, int target) {
            int si = 0;
            int ei = nums.length-1;
            int idx=-1;
            while(si<=ei){
                int mid = (si+ei)/2;
                if(nums[mid] == target){
                    idx = mid;
                    break;
                }

                else if(nums[mid] < target){
                    si = mid+1;
                }

                else{
                    ei = mid-1;
                }
            }
            if(idx == -1){
                int [] arr = {-1,-1};
                return arr;
            }
            int a = idx-1;
                while( a>=0 && nums[a] == target){
                    a--;
                }
                a++;
            int b = idx+1;
                while(b< nums.length && nums[b] == target){
                    b++;
                }
                b--;
            int [] arr = {a,b};
            return arr;
        }
    }
}
