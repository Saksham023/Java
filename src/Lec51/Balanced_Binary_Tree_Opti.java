package Lec51;

public class Balanced_Binary_Tree_Opti {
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

    class Solution {
        public boolean isBalanced(TreeNode root) {
            return func(root).is_balanced;
        }

        public class Pair{
            int h = -1;
            boolean is_balanced = true;
        }

        public Pair func(TreeNode node){
            if(node == null){
                return new Pair();
            }
            Pair lp = func(node.left);
            Pair rp = func(node.right);

            Pair cur_p =  new Pair();
            int temp = Math.abs(lp.h-rp.h);
            cur_p.is_balanced = lp.is_balanced && rp.is_balanced && temp <= 1;
            temp = Math.max(lp.h, rp.h) + 1;
            cur_p.h = temp;

            return cur_p;

        }


    }
}
