package Lec51;

import java.util.ArrayList;
import java.util.List;

public class Path_Sum_3 {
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

    // Sir Solution
    class Solution {
        public int pathSum(TreeNode root, int targetSum) {
            if (root == null) {
                return 0;
            }

            int count = SelfNodePath(root,targetSum);//0
            int left_path = pathSum(root.left, targetSum);
            int right_path = pathSum(root.right, targetSum);
            return count + left_path + right_path;
        }

        private int SelfNodePath(TreeNode root,int targetSum) {
            if(root==null) {
                return 0;
            }

            int count =0;
            if(targetSum-root.val==0) {
                count+=1;
            }
            count+=SelfNodePath(root.left, targetSum-root.val);
            count+=SelfNodePath(root.right, targetSum-root.val);
            return count;
        }
    }





    // My Solution
    class SolutionMy {
        public int pathSum(TreeNode root, int targetSum) {
            List<Integer> list = new ArrayList<>();
            return func(root, targetSum, list);
        }

        public int func(TreeNode node, int target, List<Integer> list){
            if(node == null){
                return 0;
            }
            int ans = 0;
            if(node.val == target){
                ans++;
            }
            for(int i=0; i<list.size(); i++){
                list.set(i, list.get(i)+node.val);
                if(list.get(i) == target){
                    ans++;
                }
            }
            list.add(node.val);
            int lc = func(node.left, target, list);
            int rc = func(node.right, target, list);
            list.remove(list.size()-1);
            for(int i=0; i<list.size(); i++){
                list.set(i, list.get(i)-node.val);
            }
            return ans+lc+rc;
        }
    }
}
