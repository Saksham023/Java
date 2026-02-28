package abcd;

public class Lowest_Common_Ancestor_of_a_Binary_Search_Tree {
    public static void main(String[] args) {

    }

    public class TreeNode {
       int val;
       TreeNode left;
       TreeNode right;
       TreeNode(int x) { val = x; }
   }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root==null){
            return null;
        }

        if(root.val == p.val || root.val == q.val){
            return root;
        }

        if(root.val > p.val && root.val > q.val){
            return lowestCommonAncestor(root.left, p, q);
        }
        else if(root.val < p.val && root.val < q.val){
            return lowestCommonAncestor(root.right, p, q);
        }
        return root;

//        if(left!=null && right!=null){
//            return root;
//        }
//        if(left!=null){
//            return left;
//        }
//        return right;
    }
}
