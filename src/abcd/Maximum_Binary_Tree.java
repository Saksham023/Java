package abcd;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Maximum_Binary_Tree {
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
        public TreeNode constructMaximumBinaryTree(int[] nums) {
            return func(nums, 0, nums.length-1);
        }

        public TreeNode func(int[] arr, int si, int ei){
            if(si>ei){
                return null;
            }

            int max = max(arr, si, ei);
            TreeNode node = new TreeNode(arr[max]);
            node.left = func(arr, si, max-1);
            node.right = func(arr, max+1, ei);

            return node;
        }

        public int max(int [] arr, int si, int ei){
            int ans = -1;
            for(int i=si; i<=ei; i++){
                if(ans==-1 || arr[i] > arr[ans]){
                    ans = i;
                }
            }
            return ans;
        }
    }
}
