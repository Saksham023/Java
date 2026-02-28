package abcd;

public class Binary_Tree_Pruning {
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

    public TreeNode pruneTree(TreeNode root) {
        if(root == null) {
            return null;
        }

        root.left = pruneTree(root.left);
        root.right = pruneTree(root.right);

        if (root.val == 0 && root.left == null && root.right == null) {
            return null;
        }

        return root;
    }







//    public TreeNode pruneTree(TreeNode root) {
//        if(root == null || func(root)){
//            return null;
//        }
//        return root;
//    }
//
//    public boolean func(TreeNode root){
//        if(root == null){
//            return true;
//        }
//        boolean left = func(root.left);
//        if(left){
//            root.left = null;
//        }
//        boolean right = func(root.right);
//        if(func(root.right)){
//            root.right = null;
//        }
//
//        return root.val==0 && left && right;
//    }
}
