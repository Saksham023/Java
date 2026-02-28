package abcd;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Unique_Binary_Search_Trees_II {
    public static void main(String[] args) {

    }

    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;

        }
    }

    public List<TreeNode> generateTrees(int n) {
        List<TreeNode>[][] dp = new List[n+1][n+1];
        for(List<TreeNode> [] a : dp){
            Arrays.fill(a, null);
        }
        return func(1, n, dp);
    }

    public List<TreeNode> func(int si, int ei, List<TreeNode>[][] dp){
        List<TreeNode> list = new ArrayList<>();
        if(si==ei){
            TreeNode node = new TreeNode(si);
            list.add(node);
            return list;
        }
        if(si>ei){
            list.add(null);
            return list;
        }

        if(dp[si][ei] != null){
            return dp[si][ei];
        }

        for(int i=si; i<=ei; i++){
            List<TreeNode> left = func(si, i-1, dp);
            List<TreeNode> right = func(i+1, ei, dp);

            for(int x=0; x<left.size(); x++){
                for(int z=0; z<right.size(); z++){
                    TreeNode node = new TreeNode(i);
                    node.left = left.get(x);
                    node.right = right.get(z);

                    list.add(node);
                }
            }
        }

        return dp[si][ei] = list;
    }
}