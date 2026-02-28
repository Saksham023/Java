package abcd;

public class Minimum_Depth_of_Binary_Tree {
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

    public int minDepth(TreeNode root) {
        if(root==null) return 0;
        int l=minDepth(root.left);
        int r=minDepth(root.right);
        if(l==0||r==0){
            return Math.max(l,r)+1;
        }
        return Math.min(l,r)+1;
    }


//    public int minDepth(TreeNode root) {
//        if(root == null){
//            return 0;
//        }
//
//        if(root.right == null && root.left != null){
//            int left = minDepth(root.left);
//            return left+1;
//        }
//        else if(root.right != null && root.left == null){
//            int right = minDepth(root.right);
//            return right+1;
//        }
//        int left = minDepth(root.left);
//        int right = minDepth(root.right);
//
//
//        return Math.min(left, right) + 1;
//    }

}
