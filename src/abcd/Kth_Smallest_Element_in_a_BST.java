package abcd;

import java.util.ArrayList;

public class Kth_Smallest_Element_in_a_BST {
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


    public int kthSmallest(TreeNode root, int k) {
        ArrayList<Integer> list = new ArrayList<>();
        func(root, list);
        return list.get(k-1);
    }

    public void func(TreeNode root, ArrayList<Integer> list){
        if(root==null){
            return;
        }

        func(root.left, list);
        list.add(root.val);
        func(root.right, list);
    }










//    int count = 0;
//    public int kthSmallest(TreeNode root, int k) {
//        if(root==null){
//            return -1;
//        }
//
//        int n = kthSmallest(root.left, k);
//        if(n>=0){
//            return n;
//        }
//        count++;
//        if(count == k){
//            return root.val;
//        }
//        n = kthSmallest(root.right, k);
//        return n;
//    }
}
