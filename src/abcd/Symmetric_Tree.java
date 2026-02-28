package abcd;

import java.util.LinkedList;

public class Symmetric_Tree {
    public static void main(String[] args) {

    }

    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public boolean isSymmetric(TreeNode root) {
        if(root==null){
            return true;
        }
        return compare(root.left, root.right);
    }

    public boolean compare(TreeNode n1, TreeNode n2){
        if(n1==null && n2==null){
            return true;
        }
        else if(n1==null || n2==null){
            return false;
        }


        return compare(n1.left, n2.right) && compare(n1.right, n2.left) && n1.val==n2.val;
    }



//    public boolean isSymmetric(TreeNode root) {
//        TreeNode ri = root.right;
//        TreeNode left = invert(root.left);
//
//        return isSame(ri, left);
//    }
//
//    public boolean isSame(TreeNode n1, TreeNode n2){
//        if(n1==null && n2==null){
//            return true;
//        }
//        else if(n1==null || n2==null){
//            return false;
//        }
//        boolean left = isSame(n1.left, n2.left);
//        boolean right = isSame(n1.right, n2.right);
//        boolean curr = n1.val == n2.val;
//
//        return left&&right&&curr;
//    }
//
//    public TreeNode invert(TreeNode root){
//        if(root==null){
//            return null;
//        }
//        TreeNode temp = invert(root.left);
//        root.left = invert(root.right);
//        root.right = temp;
//        return root;
//    }


}
