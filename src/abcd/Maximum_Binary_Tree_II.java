package abcd;

import com.sun.source.tree.Tree;

public class Maximum_Binary_Tree_II {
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
        public TreeNode insertIntoMaxTree(TreeNode root, int val) {
            return func(root, val);
        }

        public TreeNode func(TreeNode root, int val){
            if(root==null){
                return new TreeNode(val);
            }


            if(root.val < val){
                TreeNode nn = new TreeNode(val);
                nn.left = root;
                return nn;
            }

            root.right = func(root.right, val);

            return root;
        }
    }
}
