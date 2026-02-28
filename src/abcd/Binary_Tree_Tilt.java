package abcd;

public class Binary_Tree_Tilt {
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

    public int findTilt(TreeNode root) {
        func(root);
        return ans;
    }

    int ans = 0;

    public sum func(TreeNode root){
        if(root==null){
            return new sum();
        }
        sum curr = new sum();
        sum left = func(root.left);
        sum right = func(root.right);
        curr.su = left.su + right.su + root.val;
        root.val = Math.abs(left.su-right.su);
        ans += root.val;
        return curr;
    }

    public class sum{
        int su = 0;
    }

}
