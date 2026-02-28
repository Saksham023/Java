package abcd;

import java.util.HashMap;
import java.util.LinkedList;

public class Maximum_Width_of_Binary_Tree {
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
        public int widthOfBinaryTree(TreeNode root) {
            HashMap<Integer, Long> left = new HashMap<>();
            HashMap<Integer, Long> right = new HashMap<>();

            LinkedList<Pair> q = new LinkedList<>();
            Pair pp = new Pair();
            pp.posi = 1;
            pp.nn = root;
            q.add(pp);
            int lvl=1;
            while (!q.isEmpty()){
                int size = q.size();
                for(int i=0; i<size; i++){
                    Pair temp = q.remove();
                    if(left.containsKey(lvl)){
                        if(left.get(lvl) > temp.posi){
                            left.put(lvl, temp.posi);
                        }
                    }
                    else{
                        left.put(lvl, temp.posi);
                    }

                    if(right.containsKey(lvl)){
                        if(right.get(lvl) < temp.posi){
                            right.put(lvl, temp.posi);
                        }
                    }
                    else{
                        right.put(lvl, temp.posi);
                    }


                    if(temp.nn.left != null){
                        Pair left_pp = new Pair();
                        left_pp.posi = (2*temp.posi) - 1;
                        left_pp.nn = temp.nn.left;
                        q.add(left_pp);
                    }

                    if(temp.nn.right != null){
                        Pair right_pp = new Pair();
                        right_pp.posi = (2*temp.posi);
                        right_pp.nn = temp.nn.right;
                        q.add(right_pp);
                    }
                }
                lvl++;
            }

            lvl = 1;
            long ans = Long.MIN_VALUE;
            while (left.containsKey(lvl) && right.containsKey(lvl)){
                long lef = left.get(lvl);
                long rig = right.get(lvl);
                long temp = rig - lef;
                if(temp > ans){
                    ans = temp;
                }
                lvl++;
            }

            return (int) ans+1;
        }

        public class Pair{
            long posi;
            TreeNode nn;
        }
    }
}
