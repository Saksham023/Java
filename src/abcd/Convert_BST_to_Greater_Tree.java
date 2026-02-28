package abcd;

public class Convert_BST_to_Greater_Tree {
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

    public TreeNode convertBST(TreeNode root) {
        func(root);
        return root;
    }

    int add = 0;

    public void func(TreeNode root){
        if(root==null){
            return;
        }
        func(root.right);
        root.val += add;
        add = root.val;
        func(root.left);
    }
}
