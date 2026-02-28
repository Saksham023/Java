package abcd;

public class Insert_into_a_Binary_Search_Tree {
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


    public TreeNode insertIntoBST(TreeNode root, int val) {
        if(root==null){
            return new TreeNode(val);
        }

        if(root.val < val){
            if(root.right==null){
                root.right = new TreeNode(val);
            }
            else{
                root.right = insertIntoBST(root.right, val);
            }
        }
        else{
            if(root.left==null){
                root.left = new TreeNode(val);
            }
            else{
                root.left = insertIntoBST(root.left, val);
            }
        }
        return root;
    }


//    public TreeNode insertIntoBST(TreeNode root, int val) {
//        if(root==null){
//            return new TreeNode(val);
//        }
//        func(root, val);
//        return root;
//    }
//
//    public void func(TreeNode root, int val){
//        if(root.val < val){
//            if(root.right == null){
//                root.right = new TreeNode(val);
//            }
//            else{
//                func(root.right, val);
//            }
//        }
//        else{
//            if(root.left == null){
//                root.left = new TreeNode(val);
//            }
//            else{
//                func(root.left, val);;
//            }
//        }
//    }
}
