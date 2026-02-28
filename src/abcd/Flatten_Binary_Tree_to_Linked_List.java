package abcd;

import java.util.ArrayList;

public class Flatten_Binary_Tree_to_Linked_List {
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

    TreeNode prev = null;
    public void flatten(TreeNode root) {
        if(root == null){
            return;
        }
        flatten(root.right);
        flatten(root.left);
        root.right = prev;
        root.left = null;
        prev = root;
    }

//    public void flatten(TreeNode root) {
//        if(root == null){
//            return;
//        }
//        ArrayList<Integer> list = new ArrayList<>();
//        func(root, list);
//        System.out.println(list);
//        list.remove(0);
//        for(int n : list){
//            root.right = new TreeNode(n);
//            root.left = null;
//            root = root.right;
//        }
//    }
//
//    public void func(TreeNode root, ArrayList<Integer> list){
//        if(root == null){
//            return;
//        }
//        list.add(root.val);
//        func(root.left, list);
//        func(root.right, list);
//    }
}
