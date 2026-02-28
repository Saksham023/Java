package abcd;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;

public class Smallest_Subtree_with_all_the_Deepest_Nodes {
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

    public TreeNode subtreeWithAllDeepest(TreeNode root) {
        LinkedList<TreeNode> queue = new LinkedList<>();
        LinkedList<TreeNode> helper = new LinkedList<>();
        queue.add(root);
        ArrayList<TreeNode> list = new ArrayList<>();

        while(!queue.isEmpty()){
            int si = queue.size();
            list.clear();;
            for(int i=0; i<si; i++){
                TreeNode temp = queue.pop();
                list.add(temp);
                if(temp.left != null){
                    queue.add(temp.left);
                }
                if(temp.right != null){
                    queue.add(temp.right);
                }
            }
        }
        if(list.size() < 2){
            return list.get(0);
        }
        TreeNode ans = parent(root, list.get(0), list.get(1));
        for(int i=2; i<list.size(); i++){
            ans = parent(root, ans, list.get(i));
        }
        return ans;
    }

    public TreeNode parent(TreeNode root, TreeNode t1, TreeNode t2){
        if(root==null){
            return null;
        }
        if(root==t1 || root==t2){
            return root;
        }

        TreeNode left = parent(root.left, t1, t2);
        TreeNode right = parent(root.right, t1, t2);

        if(left != null && right != null){
            return root;
        }
        else if(left!=null){
            return left;
        }
        else{
            return right;
        }
    }
}
