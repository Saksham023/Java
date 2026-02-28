package abcd;

public class Longest_Univalue_Path {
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




    int ans;
    public int longestUnivaluePath(TreeNode root) {
        ans = 0;
        arrowLength(root);
        return ans;
    }
    public int arrowLength(TreeNode node) {
        if (node == null) return 0;
        int left = arrowLength(node.left);
        int right = arrowLength(node.right);
        int arrowLeft = 0, arrowRight = 0;
        if (node.left != null && node.left.val == node.val) {
            arrowLeft += left + 1;
        }
        if (node.right != null && node.right.val == node.val) {
            arrowRight += right + 1;
        }
        ans = Math.max(ans, arrowLeft + arrowRight);
        return Math.max(arrowLeft, arrowRight);
    }




   // Slower
//   public class group{
//        int all_max = Integer.MIN_VALUE;
//        int curr_max = 0;
//        int curr_ele = 1001;
//   }
//
//    public int longestUnivaluePath(TreeNode root) {
//        if(root == null){
//            return 0;
//        }
//        group ans = func(root);
//        return ans.all_max;
//    }
//
//    public group func(TreeNode root){
//        if(root == null){
//            return new group();
//        }
//        group ans = new group();
//        group left = func(root.left);
//        group right = func(root.right);
//        if(left.curr_ele == right.curr_ele && right.curr_ele == root.val){
//            ans.curr_max = Math.max(right.curr_max, left.curr_max) + 1;
//            ans.curr_ele = root.val;
//            int temp = left.curr_max + right.curr_max + 2;
//            ans.all_max =Math.max(Math.max(ans.curr_max, temp),Math.max(right.all_max, left.all_max));
//            return ans;
//        }
//        else if(right.curr_ele == root.val){
//            ans.curr_max = right.curr_max + 1;
//        }
//        else if(left.curr_ele == root.val){
//            ans.curr_max = left.curr_max + 1;
//        }
//        else{
//            ans.curr_max = 0;
//        }
//
//        ans.curr_ele = root.val;
//        ans.all_max = Math.max(ans.curr_max, Math.max(right.all_max, left.all_max));
//        return ans;
//    }
}
