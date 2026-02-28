package abcd;

public class Binary_Tree_Maximum_Path_Sum {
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

    public int maxPathSum(TreeNode root) {
        ans = Integer.MIN_VALUE;
        func(root);
        return ans;
    }

    public int func(TreeNode root){
        if(root==null){
            return 0;
        }

        int left = func(root.left);
        int right = func(root.right);
//        System.out.println(root.val+"   "+left+"   "+right);
        ans = Math.max(ans, Math.max(root.val, Math.max(root.val+left, Math.max(root.val+right, root.val+right+left))));

        return Math.max(root.val, Math.max(root.val+left, root.val+right));
    }












//    public int maxPathSum(TreeNode root) {
//        return func(root).ans;
//    }
//
//
//    public pair func(TreeNode root){
//        if(root==null){
//            pair ret = new pair();
//            ret.ans = Integer.MIN_VALUE/2;
//            ret.joint = false;
//
//            return ret;
//        }
//
//        pair left_ans = func(root.left);
//        pair right_ans = func(root.right);
//        int only_head = root.val;
//
//        int left_head = left_ans.ans+root.val;
//        int right_head = right_ans.ans+root.val;
//        int inc_head = left_ans.ans + right_ans.ans + only_head;
//        int ans;
//
//        if(left_ans.joint && right_ans.joint){
//            ans = Math.max(Math.max(left_ans.ans, right_ans.ans), Math.max(only_head, Math.max(inc_head, Math.max(left_head, right_head))));
//        }
//        else if(left_ans.joint){
//            ans = Math.max(Math.max(left_ans.ans, right_ans.ans), Math.max(only_head, left_head));
//        }
//        else if(right_ans.joint){
//            ans = Math.max(Math.max(left_ans.ans, right_ans.ans), Math.max(only_head, right_head));
//        }
//        else{
//            ans = Math.max(Math.max(left_ans.ans, right_ans.ans), only_head);
//        }
//        pair ret = new pair();
//        ret.ans = ans;
//        System.out.println(ans);
//
//        if(ans==left_ans.ans || ans==right_ans.ans || ans==inc_head){
//            ret.joint = false;
//        }
//        else{
//            ret.joint = true;
//        }
//
//        return ret;
//    }
//
//    public class pair{
//        int ans;
//        boolean joint;
//    }
}
