package abcd;

import Lec41.P;

import java.util.LinkedList;

public class Check_Completeness_of_a_Binary_Tree {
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
        public boolean isCompleteTree(TreeNode root) {
            LinkedList<TreeNode> queue = new LinkedList<>();
            queue.add(root);

            while (!queue.isEmpty()){
                int size = queue.size();
                boolean isCom = true;
                for(int i=0; i<size; i++){
                    TreeNode temp = queue.remove();

                    if(!isCom){
                        if(temp.left!=null || temp.right!=null){
                            return false;
                        }
                    }
                    if(temp.right==null || temp.left==null){
                        if(isCom){
                            isCom = false;
                        }
                    }
                    if(temp.left==null && temp.right!=null){
                        return false;
                    }

                    if(root.left != null){
                        queue.add(root.left);
                    }
                    if(root.right != null){
                        queue.add(root.right);
                    }
                }
            }

            return true;
        }
    }













    // Incorrect
//    class Solution {
//        public boolean isCompleteTree(TreeNode root) {
//            Pair ans = func(root);
//            return ans.isComplete;
//        }
//
//        public Pair func(TreeNode root){
//            if(root==null){
//                return new Pair();
//            }
//
//            Pair left = func(root.left);
//            Pair right = func(root.right);
//
//            Pair curr = new Pair();
//            if(left.isComplete && right.isComplete && (left.ht == right.ht || left.ht-1 == right.ht)){
//                curr.isComplete = true;
//            }
//            else{
//                curr.isComplete = false;
//            }
//
//            curr.ht = Math.min(left.ht, right.ht) + 1;
//
//
//            return curr;
//        }
//
//        public class Pair{
//            boolean isComplete = true;
//            int ht = -1;
//        }
//    }
}
