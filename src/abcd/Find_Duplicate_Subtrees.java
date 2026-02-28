package abcd;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class Find_Duplicate_Subtrees {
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


    class Solution {
        public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
            HashSet<TreeNode> dup = new HashSet<>();
            HashMap<String, TreeNode> map = new HashMap<>();
            func(dup, map, root, false, false);

            return new ArrayList<>(dup);
        }

        public StringBuilder func(HashSet<TreeNode> dup, HashMap<String, TreeNode> map, TreeNode node, boolean left, boolean right){
            if(node==null && left){
                return new StringBuilder("lnull");
            }
            if(node==null && right){
                return new StringBuilder("rnull");
            }
            // if(node==null){
            //     return "null";
            // }

            StringBuilder le = func(dup, map, node.left, true, false);
            StringBuilder ri = func(dup, map, node.right, false, true);

            StringBuilder curr = new StringBuilder();
            curr.append(le);
            curr.append(node.val);
            curr.append(ri);

            if(map.containsKey(curr.toString())){
                dup.add(map.get(curr.toString()));
            }
            else{
                map.put(curr.toString(), node);
            }

            return curr;
        }
    }
}
