package abcd;

import java.util.ArrayList;
import java.util.List;

public class Flip_Binary_Tree_To_Match_Preorder_Traversal {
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
        int [] voy;
        List<Integer> list;
        int index;

        public List<Integer> flipMatchVoyage(TreeNode root, int[] voyage) {
            this.voy = voyage;
            this.index = 0;
            this.list = new ArrayList<>();

            func(root);
            if(list.size()>0 && list.get(list.size()-1)==-1){
                list.clear();
                list.add(-1);
            }

            return list;
        }

        public void func(TreeNode node){
            if(node==null){
                return;
            }

            if(node.val != voy[index]){
                list.clear();
                list.add(-1);
                return;
            }
            index++;

            if(node.left!=null && index<voy.length && node.left.val != voy[index]){
                list.add(node.val);
                func(node.right);
                func(node.left);
            }
            else{
                func(node.left);
                func(node.right);
            }
        }
    }
}
