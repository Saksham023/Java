package abcd;

public class Merge_Sorted_Array {
    public static void main(String[] args) {

    }

    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int [] ans = new int[m+n];
        int i = 0, j=0, t=0;

        while(i<m && j<n){
            if(nums1[i] < nums2[j]){
                ans[t++] = nums1[i];
//                System.out.println(nums1[i] + "  " + i);
                i++;
            }
            else{
                ans[t++] = nums2[j];
//                System.out.println(nums1[j] + "  " + j);
                j++;
            }
        }

        System.out.println(j);
        System.out.println(i);

        for(int z=i; z<m; z++){
            ans[t++] = nums1[z];
        }

        for(int z=j; z<n; z++){
            ans[t++] = nums1[z];
        }

        System.arraycopy(ans, 0, nums1, 0, ans.length);
    }
}
