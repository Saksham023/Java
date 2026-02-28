package abcd;

import java.util.*;

public class Average_of_Levels_in_Binary_Tree {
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

    public List<Double> averageOfLevels(TreeNode root) {
        Queue<TreeNode> queue=new LinkedList();
        List<Double> output=new LinkedList();
        if(root==null) return output;

        queue.add(root);
        while(!queue.isEmpty()){
            double totalSum=0;
            int qSize=queue.size();
            for(int i=0;i<qSize;i++){
                TreeNode current=queue.remove();
                totalSum+=current.val;

                if(current.left!=null) queue.add(current.left);
                if(current.right!=null) queue.add(current.right);
            }
            output.add(totalSum/qSize);
        }
        return output;
    }






//    public List<Double> averageOfLevels(TreeNode root) {
//        if(root == null){
//            return null;
//        }
//        List<Double> list = new ArrayList<>();
//        LinkedList<TreeNode> pri_queue = new LinkedList<>();
//        LinkedList<TreeNode> helper = new LinkedList<>();
//
//        pri_queue.add(root);
//        list.add((double) root.val);
//        double sum = 0;
//        while(!pri_queue.isEmpty()){
//            TreeNode temp = pri_queue.remove();
//
//            if(temp.left != null){
//                helper.add(temp.left);
//                sum += temp.left.val;
//            }
//            if(temp.right != null){
//                helper.add(temp.right);
//                sum += temp.right.val;
//            }
//
//            if(pri_queue.isEmpty() && helper.size()>0){
//                pri_queue = helper;
////                Double sum = (double) 0;
////                for(TreeNode i : pri_queue){
////                    sum += i.val;
////                }
//                list.add(sum/pri_queue.size());
//                sum = 0;
//                helper = new LinkedList<>();
//            }
//        }
//        return list;
//    }
}
