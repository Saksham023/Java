package abcd;

import Lec40.Queue;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Binary_Tree_Level_Order_Traversal_II {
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

    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        if(root==null){
            return new ArrayList<>();
        }
        List<List<Integer>> list = new ArrayList<>();
        LinkedList<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while(!queue.isEmpty()){
            int si = queue.size();
            List<Integer> temp = new ArrayList<>();
            for(int i=0; i<si; i++){
                TreeNode tem = queue.remove();
                temp.add(tem.val);

                if(tem.left != null){
                    queue.add(tem.left);
                }
                if(tem.right != null){
                    queue.add(tem.right);
                }
            }
            list.add(0, temp);
        }

        return list;
    }
}
