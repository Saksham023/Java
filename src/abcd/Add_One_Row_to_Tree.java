package abcd;

import java.util.LinkedList;

public class Add_One_Row_to_Tree {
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

    public TreeNode addOneRow(TreeNode root, int val, int depth) {
        if(depth == 1){
            TreeNode head = new TreeNode(val);
            head.left = root;
            return head;
        }

        return func(root, 1, depth, val);
    }

    public TreeNode func(TreeNode root, int d, int depth, int val){
        if(root==null){
            return null;
        }


        if(d == (depth-1)){
            TreeNode left = new TreeNode(val);
            TreeNode right = new TreeNode(val);

            left.left = root.left;
            right.right = root.right;

            root.left = left;
            root.right = right;
            return root;
        }

        root.left = func(root.left, d+1, depth, val);
        root.right = func(root.right, d+1, depth, val);

        return root;
    }
















//    public TreeNode addOneRow(TreeNode root, int val, int depth) {
//        if(depth == 1){
//            return new TreeNode(val, root, null);
//        }
//        if(depth == 2){
//            root.left = new TreeNode(val, root.left, null);
//            root.right = new TreeNode(val, null, root.right);
//            return root;
//        }
//
//        LinkedList<TreeNode> queue = new LinkedList<>();
//        int de = 1;
//        queue.add(root);
//
//        while(!queue.isEmpty()){
//            int size = queue.size();
//
//            for(int i=0; i<size; i++){
//                TreeNode temp = queue.remove();
//
//                if(temp.left != null){
//                    queue.add(temp.left);
//                }
//                if(temp.right != null){
//                    queue.add(temp.right);
//                }
//
//                if(de == (depth-1)){
//                    temp.left = new TreeNode(val, temp.left, null);
//                    temp.right = new TreeNode(val, null, temp.right);
//                }
//            }
//            de++;
//            if(de == depth){
//                break;
//            }
//        }
//        return root;
//
//    }
}
