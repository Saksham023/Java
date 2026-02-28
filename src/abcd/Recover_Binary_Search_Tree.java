package abcd;

public class Recover_Binary_Search_Tree {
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
        TreeNode first=null, second=null, prev=null;

        public void recoverTree(TreeNode root) {
            func(root);
            int temp = first.val;
            first.val = second.val;
            second.val = temp;
        }

        public void func(TreeNode node){
            if(node==null){
                return;
            }

            func(node.left);
            if(prev != null && prev.val > node.val){
                if(first == null){
                    first = prev;
                }
                second = node;
//                System.out.println(first.val+"   "+second.val);
            }
            prev = node;
            func(node.right);
        }

    }










//    class Solution {
//        public void recoverTree(TreeNode root) {
//            func(root);
//        }
//
//        public Pair func(TreeNode node){
//            if(node==null){
//                return new Pair();
//            }
//
//            Pair left = func(node.left);
//            Pair right = func(node.right);
//
//            if(left.max > node.val){
//                left.node_min.val = node.val;
//                node.val = left.max;
//                System.out.println(left.max+"   "+node.val);
//            }
//
//            if(right.min < node.val){
//                right.node_min.val = node.val;
//                node.val = right.min;
//                System.out.println(right.min+"   "+node.val);
//            }
//
//            Pair curr = new Pair();
////            curr.max = Math.max(node.val, Math.max(left.max, right.max));
////            curr.min = Math.min(node.val, Math.min(left.min, right.min));
//            if(node.val > right.max){
//                curr.max = node.val;
//                curr.node_max = node;
//            }
//            else{
//                curr.max = right.max;
//                curr.node_max = right.node_max;
//            }
//
//            if(node.val < left.min){
//                curr.min = node.val;
//                curr.node_min = node;
//            }
//            else{
//                curr.min = left.min;
//                curr.node_min = left.node_min;
//            }
//
//            return curr;
//        }
//
//        public class Pair{
//            int min = Integer.MAX_VALUE;
//            int max = Integer.MIN_VALUE;
//
//            TreeNode node_min;
//            TreeNode node_max;
//        }
//    }

}
