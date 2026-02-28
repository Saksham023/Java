package abcd;

public class Sum_of_eft_Leaves {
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

    public int sumOfLeftLeaves(TreeNode root) {
        return func(root, false);
    }

    public int func(TreeNode root, boolean left){
        if(root == null){
            return 0;
        }

        if(root.left == null && root.right == null){
            if(left){
                return root.val;
            }
            else{
                return 0;
            }
        }

        int l = func(root.left, true);
        int r = func(root.right, false);

        return l+r;
    }
}
