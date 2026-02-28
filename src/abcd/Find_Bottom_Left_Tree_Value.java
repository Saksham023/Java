package abcd;

import java.util.ArrayList;

public class Find_Bottom_Left_Tree_Value {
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

    public int findBottomLeftValue(TreeNode root) {
        ArrayList<Integer> list = new ArrayList<>();
        func(root, 0, new depth_track(), list);
        return list.get(list.size()-1);
    }

    public void func(TreeNode root, int curr, depth_track dep, ArrayList<Integer> list){
        if(root == null){
            return;
        }

        if(curr > dep.d){
            list.add(root.val);
            dep.d++;
        }
        func(root.left, curr+1, dep, list);
        func(root.right, curr+1, dep, list);
    }

    public class depth_track{
        int d = -1;
    }
}
