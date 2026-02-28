package abcd;

import java.util.*;

public class Most_Frequent_Subtree_Sum {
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


    public int[] findFrequentTreeSum(TreeNode root) {
        HashMap<Integer, Integer> map = new HashMap<>();
        func(root, map);
        int max = Integer.MIN_VALUE;
        for(int key : map.keySet()){
            if(map.get(key) > max){
                max = map.get(key);
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();

        for(int key : map.keySet()){
            if(map.get(key) == max){
                ans.add(key);
            }
        }

        int [] arr = new int[ans.size()];

        for(int i=0; i<arr.length; i++){
            arr[i] = ans.get(i);
        }

        return arr;
    }

    public int func(TreeNode root, HashMap<Integer, Integer> map){
        if(root==null){
            return 0;
        }

        int left = func(root.left, map);
        int right = func(root.right, map);

        int curr = root.val + left + right;
        map.put(curr, map.getOrDefault(curr, 0)+1);

        return curr;
    }
}
