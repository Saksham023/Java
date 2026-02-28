package Lec52;
public class Maximum_Sum_BST_in_Binary_Tree {

public class TreeNode {
          TreeNode left;
          TreeNode right;
          int val;
          TreeNode() {}
          TreeNode(int val) { this.val = val; }
          TreeNode(int val, TreeNode left, TreeNode right) {
              this.val = val;
              this.left = left;
              this.right = right;
          }
      }



     class Solution {
          public int maxSumBST(TreeNode root) {
               return isbstfun(root).ans;
          }

          public BSTPair isbstfun(TreeNode root) {
               if (root == null) {
                    return new BSTPair();

               }
               BSTPair lbstp = isbstfun(root.left);
               BSTPair rbstp = isbstfun(root.right);
               BSTPair sbstp = new BSTPair();
               long left_max = lbstp.max;
               long right_min = rbstp.min;
               if (lbstp.isbst && rbstp.isbst && left_max < root.val && root.val < right_min) {
                    sbstp.isbst = true;
                    sbstp.min = Math.min(lbstp.min, root.val);
                    sbstp.max = Math.max(rbstp.max, root.val);
                    sbstp.sum = lbstp.sum + rbstp.sum + root.val;
                    sbstp.ans = Math.max(sbstp.sum, Math.max(lbstp.ans, rbstp.ans));
                    return sbstp;
               }
               sbstp.isbst = false;
			   sbstp.min = Math.min(lbstp.min, root.val);
			   sbstp.max = Math.max(rbstp.max, root.val);
               sbstp.ans = Math.max(lbstp.ans, rbstp.ans);
               return sbstp;
          }

          public class BSTPair {
               boolean isbst = true;
               long min = Long.MAX_VALUE;
               long max = Long.MIN_VALUE;
			int ans=0;//bst ka sum
			int sum=0;// hole tree sum
          }
     }
}
