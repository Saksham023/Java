package abcd;

import Lec41.S;

import java.util.ArrayList;
import java.util.List;

public class Binary_Tree_Paths {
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

    public List<String> binaryTreePaths(TreeNode root) {
        List<String> list = new ArrayList<>();
        func(root, "", list);
        return list;
    }

    public void func(TreeNode root, String ans, List<String> list){
        if(root == null){
            return;
        }
        if(root.right == null && root.left == null){
            String temp = ans + root.val;
            list.add(temp);
            return;
        }

        func(root.left, ans+root.val+"->", list);
        func(root.right, ans+root.val+"->", list);
    }
}
