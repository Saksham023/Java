package abcd;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.TreeMap;

public class House_Robber_III {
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


    public int rob(TreeNode root) {
        Pair ans = func(root);
        return Math.max(ans.inc, ans.exc);
    }

    public Pair func(TreeNode root) {
        if(root==null){
            return new Pair(0,0);
        }
        if(root.right==null && root.left==null){
            return new Pair(root.val, 0);
        }

        Pair lef = func(root.left);
        Pair righ = func(root.right);

        Pair curr = new Pair();
        curr.inc = root.val + lef.exc + righ.exc;
        curr.exc = Math.max(lef.inc, lef.exc) + Math.max(righ.inc, righ.exc);

        return curr;
    }

    public class Pair{
        int inc;
        int exc;

        Pair(){};

        Pair(int n, int m){
            this.inc = n;
            this.exc = m;
        }
    }









//    public int rob(TreeNode root) {
//        LinkedList<TreeNode> queue = new LinkedList<>();
//        queue.add(root);
//        ArrayList<Integer> sum_array = new ArrayList<>();
//
//        while(!queue.isEmpty()){
//            int si = queue.size();
//            int sum = 0;
//            for(int i=0; i<si; i++){
//                TreeNode temp = queue.remove();
//                sum += temp.val;
//
//                if(temp.left != null){
//                    queue.add(temp.left);
//                }
//                if(temp.right != null){
//                    queue.add(temp.right);
//                }
//            }
//            sum_array.add(sum);
//        }
//        return func(sum_array);
//
//    }
//
//    public int func(ArrayList<Integer> arr){
//        if(arr.size()==1){
//            return arr.get(0);
//        }
//        int [] dp = new int[arr.size()];
//        dp[0] = arr.get(0);
//        dp[1] = Math.max(arr.get(0), arr.get(1));
//
//        for(int i=2; i<arr.size(); i++){
//            int dont_rob = dp[i-1];
//            int rob = dp[i-2] + arr.get(i);
//            dp[i] = Math.max(dont_rob, rob);
//        }
//
//        int ans = 0;
//        for(int i=0; i<dp.length; i++){
//            if(dp[i] > ans){
//                ans = dp[i];
//            }
//        }
//        return ans;
//    }
}
