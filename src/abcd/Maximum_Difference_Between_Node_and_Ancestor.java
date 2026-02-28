package abcd;

import java.util.ArrayList;
import java.util.Arrays;

public class Maximum_Difference_Between_Node_and_Ancestor {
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

    public int maxAncestorDiff(TreeNode root) {
        if(root==null){
            return 0;
        }
        return func(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public int func(TreeNode root, int max, int min){
        if(root==null){
            return max-min;
        }
        int ma = Math.max(root.val, max);
        int mi = Math.min(root.val, min);
        int left = func(root.left, ma, mi);
        int right = func(root.right, ma, mi);

        return Math.max(left, right);
    }



    // Slower
//    public int maxAncestorDiff(TreeNode root) {
//        ArrayList<Integer> list = new ArrayList<>();
//        return func(root, list);
//    }
//
//    public int func(TreeNode root, ArrayList<Integer> list){
//        if(root==null){
//            return Integer.MIN_VALUE;
//        }
//        int curr = -1;
//        for(int i=0; i<list.size(); i++){
//            int temp = Math.abs(root.val - list.get(i));
//            if(temp > curr){
//                curr = temp;
//            }
//        }
//        list.add(root.val);
//        int left = func(root.left, list);
//        int right = func(root.right, list);
//        list.remove(list.size()-1);
//
//        return Math.max(curr, Math.max(left, right));
//    }
}
