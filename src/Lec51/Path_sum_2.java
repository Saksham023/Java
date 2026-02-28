package Lec51;

import java.util.ArrayList;
import java.util.List;

public class Path_sum_2 {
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
        public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
            List<Integer> list = new ArrayList<>();
            List<List<Integer>> ans = new ArrayList<>();
            func(root, targetSum, list, ans);
            return ans;
        }

        public void func(TreeNode node, int target, List<Integer> list, List<List<Integer>> ans){
            if(node == null){
                return;
            }
            if(node.left == null && node.right == null && target-node.val == 0){
                list.add(node.val);
                ans.add(new ArrayList<>(list));
                list.remove(list.size()-1);
                return;
            }
            list.add(node.val);
            func(node.left, target-node.val, list, ans);
            func(node.right, target-node.val, list, ans);
            list.remove(list.size()-1);
        }
    }
}
