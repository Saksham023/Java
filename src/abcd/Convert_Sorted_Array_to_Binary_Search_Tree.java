package abcd;

public class Convert_Sorted_Array_to_Binary_Search_Tree {
    public static void main(String[] args) {

    }


    public class TreeNode {
       int val;
       TreeNode left;
       TreeNode right;
       TreeNode() {}
       TreeNode(int val) { this.val = val; }
       TreeNode(int val, TreeNode left, TreeNode right) {
           this.val = val;
           this.left = left;
           this.right = right;
       }
    }

    public TreeNode sortedArrayToBST(int[] nums) {
        return func(nums, 0, nums.length-1);
    }

    public TreeNode func(int [] arr, int si, int ei){
        if(si > ei){
            return null;
        }

        int mid = (si+ei)/2;
        TreeNode nn = new TreeNode(arr[mid]);
        nn.left = func(arr, si, mid-1);
        nn.right = func(arr, mid+1, ei);

        return nn;
    }

}
