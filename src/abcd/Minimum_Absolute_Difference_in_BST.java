package abcd;

public class Minimum_Absolute_Difference_in_BST {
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

    public int getMinimumDifference(TreeNode root) {
        if(root==null){
            return Integer.MAX_VALUE;
        }
        int cl = Integer.MAX_VALUE;
        int cr = Integer.MAX_VALUE;
        if(root.left != null){
            cl = root.val - root.left.val;
        }
        if(root.right != null){
            cr = root.right.val - root.val;
        }

        int left = getMinimumDifference(root.left);
        int right = getMinimumDifference(root.right);

        return Math.min(Math.min(cl,cr), Math.min(left, right));
    }

//    public int func(TreeNode root){
//        if(root==null){
//            return Integer.MAX_VALUE;
//        }
//        int cl = Integer.MAX_VALUE;
//        int cr = Integer.MAX_VALUE;
//        if(root.left != null){
//            cl = root.val - root.left.val;
//        }
//        if(root.right != null){
//            cr = root.right.val - root.val;
//        }
//
//        int left = func(root.left);
//        int right = func(root.right);
//
//        return Math.min(Math.min(cl,cr), Math.min(left, right));
//    }
}
