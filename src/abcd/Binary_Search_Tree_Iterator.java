package abcd;

import java.util.ArrayList;

public class Binary_Search_Tree_Iterator {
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

    class BSTIterator {

        ArrayList<Integer> list;
        int n;

        public BSTIterator(TreeNode root) {
            list = new ArrayList<>();
            inOrder(root);
            n = -1;
        }

        public void inOrder(TreeNode node){
            if(node==null){
                return;
            }

            inOrder(node.left);
            list.add(node.val);
            inOrder(node.right);
        }

        public int next() {
            n++;
            return list.get(n);
        }

        public boolean hasNext() {
            return n!=(list.size()-1);
        }
    }


}
