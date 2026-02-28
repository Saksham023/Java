package abcd;

public class Distribute_Coins_in_Binary_Tree {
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


    class Solution {
        int ans;
        public int distributeCoins(TreeNode root) {
            ans = 0;
            func(root);
            return ans;
        }

        public int func(TreeNode root){
            if(root==null){
                return 0;
            }

            int left = func(root.left);
            int right = func(root.right);

            ans += (Math.abs(left) + Math.abs(right));

            return (root.val + left + right -1);
        }
    }
}
