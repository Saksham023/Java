package abcd;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Objects;

public class Find_Mode_in_Binary_Search_Tree {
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

    public int[] findMode(TreeNode root) {
        HashMap<Integer, Integer> map = new HashMap<>();
        func(root, map);
        int val = Collections.max(map.values());
        ArrayList<Integer> list = new ArrayList<>();
        for(int i : map.keySet()){
            if(map.get(i) == val){
                list.add(i);
            }
        }
        int [] arr = new int[list.size()];
        for(int i=0; i<list.size(); i++){
            arr[i] = list.get(i);
        }
        return arr;
    }

    public void func(TreeNode root, HashMap<Integer, Integer> map){
        if(root == null){
            return;
        }

        map.put(root.val, map.getOrDefault(root.val, 0) + 1);
        func(root.left, map);;
        func(root.right, map);;
    }
}
