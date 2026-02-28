package abcd;

import com.sun.source.tree.Tree;

import java.util.ArrayList;
import java.util.LinkedList;

public class tryques {
    public static void main(String[] args) {
        func(new int[]{4,6,8,4});
    }

    public static void func(int [] arr){
        TreeNode root = new TreeNode(arr[0]);
        for(int i=1; i<arr.length; i++){
            add(root, arr[i]);
        }

        LinkedList<TreeNode> q = new LinkedList<>();
        ArrayList<Integer> list = new ArrayList<>();
        q.add(root);

        while (!q.isEmpty()){
            int size = q.size();

            for(int i=0; i<size; i++){
                TreeNode temp = q.remove();
                System.out.print(temp.val+" ");
                if(i==0){
                    list.add(temp.val);
                }

                if(temp.left != null){
                    q.add(temp.left);
                }
                if(temp.right != null){
                    q.add(temp.right);
                }
            }
        }
    }

    public static TreeNode add(TreeNode node, int val){
        if(node == null){
            return new TreeNode(val);
        }

        if(node.val <= val){
            node.right = add(node.right, val);
        }
        else{
            node.left = add(node.left, val);
        }

        return node;
    }

    public static class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;

        public TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
        public TreeNode(int val) {
            this.val = val;
            this.left = null;
            this.right = null;
        }
    }
}
