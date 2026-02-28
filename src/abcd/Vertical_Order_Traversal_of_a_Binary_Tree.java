package abcd;

import java.util.*;

public class Vertical_Order_Traversal_of_a_Binary_Tree {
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

    public class Pair{
        TreeNode node;
        int vt=0;
        int hori=0;
    }


    public List<List<Integer>> verticalTraversal(TreeNode root) {
        TreeMap<Integer, ArrayList<Pair>> map = new TreeMap<>();

        LinkedList<Pair> queue = new LinkedList<>();
        Pair tem = new Pair();
        tem.node = root;
        tem.vt = 0;
        tem.hori = 0;
        queue.add(tem);

        while (!queue.isEmpty()){
            int size = queue.size();

            for(int i=0; i<size; i++) {
                Pair temp = queue.remove();
                if(!map.containsKey(temp.vt)){
                    map.put(temp.vt, new ArrayList<>());
                }
                map.get(temp.vt).add(temp);

                if(temp.node.left != null){
                    Pair temp1 = new Pair();
                    temp1.node = temp.node.left;
                    temp1.hori = temp.hori+1;
                    temp1.vt = temp.vt - 1;
                    queue.add(temp1);
                }

                if(temp.node.right != null){
                    Pair temp1 = new Pair();
                    temp1.node = temp.node.right;
                    temp1.hori = temp.hori+1;
                    temp1.vt = temp.vt + 1;
                    queue.add(temp1);
                }

            }
        }

        List<List<Integer>> ans = new ArrayList<>();
        for(int key : map.keySet()){
            List<Integer> list = new ArrayList<>();
            ArrayList<Pair> temp = map.get(key);
            Collections.sort(temp, new Comparator<Pair>() {
                @Override
                public int compare(Pair o1, Pair o2) {
                    if(o1.hori == o2.hori){
                        return o1.node.val - o2.node.val;
                    }
                    return 0;
                }
            });

            for (Pair p : temp) {
                list.add(p.node.val);
            }
            ans.add(list);
        }

        return ans;
    }





















//    TreeMap<Integer, TreeMap<Integer, ArrayList<Integer>>> map = new TreeMap<>();
//
//    public List<List<Integer>> verticalTraversal(TreeNode root) {
//        func(root, 0,0);
//        List<List<Integer>> list = new ArrayList<>();
//        for(int n : map.keySet()){
//            List<Integer> temp_list = new ArrayList<>();
//            for(int i : map.get(n).keySet()){
//                ArrayList<Integer> te = map.get(n).get(i);
//                Collections.sort(te);
//                temp_list.addAll(te);
//            }
//            list.add(temp_list);
//        }
//        return list;
//    }
//
//    public void func(TreeNode root, int x, int y){
//        if(root==null){
//            return;
//        }
//        if(map.containsKey(y)){
//            TreeMap<Integer, ArrayList<Integer>> temp = map.get(y);
//            if(temp.containsKey(x)){
//                ArrayList<Integer> list = temp.get(x);
//                list.add(root.val);
//            }
//            else{
//                ArrayList<Integer> list = new ArrayList<>();
//                list.add(root.val);
//                temp.put(x, list);
//            }
//        }
//        else{
//            TreeMap<Integer, ArrayList<Integer>> temp = new TreeMap<>();
//            ArrayList<Integer> list = new ArrayList<>();
//            list.add(root.val);
//            temp.put(x, list);
//            map.put(y, temp);
//        }
//
//        func(root.left, x+1, y-1);
//        func(root.right, x+1, y+1);
//    }
}
