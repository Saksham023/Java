package abcd;

public class Subtree_of_Another_Tree {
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

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if(root==null){
            return false;
        }
        if(root.val == subRoot.val){
            if(isSame(root, subRoot)){
                return true;
            }
        }

        if(isSubtree(root.left, subRoot)){
            return true;
        }
        if(isSubtree(root.right, subRoot)){
            return true;
        }

        return false;
    }

    public boolean isSame(TreeNode t1, TreeNode t2){
        if(t1==null && t2==null){
            return true;
        }
        if(t1==null && t2!=null){
            return false;
        }
        if(t1!=null && t2==null){
            return false;
        }
        if(t1.val != t2.val){
            return false;
        }
        if(!isSame(t1.left, t2.left)){
            return false;
        }
        if(!isSame(t1.right, t2.right)){
            return false;
        }
        return true;
    }
}
