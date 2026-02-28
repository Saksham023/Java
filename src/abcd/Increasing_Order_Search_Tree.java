package abcd;

import java.util.ArrayList;

public class Increasing_Order_Search_Tree {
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


    public TreeNode increasingBST(TreeNode root) {
        ArrayList<Integer> list = new ArrayList<>();
        func(root, list);
        TreeNode ans = new TreeNode(-1);
        TreeNode temp = ans;
        for(int n : list){
            temp.right = new TreeNode(n);
            temp = temp.right;
        }
        return ans.right;
    }

    public void func(TreeNode root, ArrayList<Integer> list){
        if(root == null){
            return;
        }

        func(root.left, list);
        list.add(root.val);
        func(root.right, list);
    }
}
