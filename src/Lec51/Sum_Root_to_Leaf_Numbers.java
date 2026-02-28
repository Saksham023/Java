package Lec51;

import javax.print.attribute.standard.ReferenceUriSchemesSupported;
import java.util.ArrayList;

public class Sum_Root_to_Leaf_Numbers {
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

    //Sir Solution
    class Solution {
        public int sumNumbers(TreeNode root) {
            return totalsum(root, 0);
        }

        private int totalsum(TreeNode root, int curr) {
            // TODO Auto-generated method stub
            if(root==null) {
                return 0;
            }
            if(root.left==null && root.right==null) {
                return curr*10+root.val;
            }


            int lf = totalsum(root.left, curr * 10 + root.val);
            int rf = totalsum(root.right, curr * 10 + root.val);
            return lf + rf;

        }

    }




    // My solution
    class SolutionMy {
        public int sumNumbers(TreeNode root) {
            ArrayList<Integer> arr = new ArrayList<>();
            arr = func(root).list;
            int ans = 0;
            for(int i=0; i<arr.size(); i++){
                ans += arr.get(i);
            }
            System.out.println(arr);
            return ans;
        }

        public class pair{
            ArrayList<Integer> list = new ArrayList<>();
            ArrayList<Integer> posi = new ArrayList<>();
        }

        public pair func(TreeNode node){
            if(node == null){
                return new pair();
            }

            pair lp = func(node.left);
            pair rp = func(node.right);

            pair sp = new pair();
            for(int i=0; i<lp.list.size(); i++){
                int temp = node.val * (int)Math.pow(10, lp.posi.get(i)+1);
                sp.list.add(temp+lp.list.get(i));
                sp.posi.add(lp.posi.get(i)+1);
            }
            for(int i=0; i<rp.list.size(); i++){
                int temp = node.val * (int)Math.pow(10, rp.posi.get(i)+1);
                sp.list.add(temp+rp.list.get(i));
                sp.posi.add(rp.posi.get(i)+1);
            }
            if(lp.list.size()==0 && rp.list.size()==0){
                sp.list.add(node.val);
                sp.posi.add(0);
            }

            return sp;
        }
    }
}
