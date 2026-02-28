package abcd;

import Lec41.P;

import java.util.*;

public class All_Nodes_Distance_K_in_Binary_Tree {
    public static void main(String[] args) {

    }

    public class TreeNode {
       int val;
       TreeNode left;
       TreeNode right;
       TreeNode(int x) { val = x; }
    }

    class Solution {
        public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
            LinkedList<TreeNode> q = new LinkedList<>();
            HashMap<Integer, TreeNode> parent = new HashMap<>();

            parent.put(root.val, null);
            q.add(root);

            TreeNode tar=null;

            while (!q.isEmpty()){
                int size = q.size();
                for(int i=0; i<size; i++){
                    TreeNode temp = q.remove();

                    if(temp.val == target.val){
                        tar = temp;
                    }

                    if(temp.left != null){
                        q.add(temp.left);
                        parent.put(temp.left.val, temp);
                    }
                    if(temp.right != null){
                        q.add(temp.right);
                        parent.put(temp.right.val, temp);
                    }
                }
            }

            HashSet<Integer> visited = new HashSet<>();
            int dis = 0;
            q.add(tar);
            List<Integer> ans = new ArrayList<>();

            while (!q.isEmpty()){
                int size = q.size();
                for(int i=0; i<size; i++){
                    TreeNode temp = q.remove();

                    if(dis==k){
                        ans.add(temp.val);
                    }

                    if(visited.contains(temp.val)){
                        continue;
                    }

                    visited.add(temp.val);

                    if(temp.left!=null && !visited.contains(temp.left.val)){
                        q.add(temp.left);
                    }

                    if(temp.right!=null && !visited.contains(temp.right.val)){
                        q.add(temp.right);
                    }

                    TreeNode pare = parent.get(temp.val);
                    if(pare!=null && !visited.contains(pare.val)){
                        q.add(pare);
                    }
                }

                dis++;
            }

            return ans;
        }
    }



















//    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
//        if(target.val == root.val){
//            List<Integer> ans = new ArrayList<>();
//            func(root, 0, 2, ans);
//            return ans;
//        }
//
//        int dep = find_dep(root, target.val, 0);
//
//        List<Integer> ans = new ArrayList<>();
//        if(dep==k){
//            ans.add(root.val);
//            func(root, 0, k, ans);
//            if(ans.contains(target.val)){
//                ans.remove(Integer.valueOf(target.val));
//            }
//        }
//
//        else if(dep > k){
//            func(root);
//        }
//
//    }
//
//    public int find_dep(TreeNode root, int k, int curr_dep){
//        if(root==null){
//            return -1;
//        }
//
//        if(root.val == k){
//            return curr_dep;
//        }
//
//        int left = find_dep(root, k, curr_dep+1);
//        if(left != -1){
//            return left;
//        }
//        int right = find_dep(root, k, curr_dep+1);
//        return right;
//    }
//
//    public void func(TreeNode root, int curr_dep, int depth, List<Integer> list){
//        if(depth<0){
//            return;
//        }
//        if(root==null){
//            return;
//        }
//
//        if(curr_dep==depth){
//            list.add(root.val);
//            return;
//        }
//
//        func(root.left, curr_dep+1, depth, list);
//        func(root.right, curr_dep+1, depth, list);
//    }


}
