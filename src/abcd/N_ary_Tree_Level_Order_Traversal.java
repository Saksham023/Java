package abcd;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class N_ary_Tree_Level_Order_Traversal {
    public static void main(String[] args) {

    }

    class Node {
        public int val;
        public List<Node> children;

        public Node() {}

        public Node(int _val) {
            val = _val;
        }

        public Node(int _val, List<Node> _children) {
            val = _val;
            children = _children;
        }
    };

    public List<List<Integer>> levelOrder(Node root) {
        if(root==null){
            return new ArrayList<>();
        }
        LinkedList<Node> queue = new LinkedList<>();
        queue.add(root);
        List<List<Integer>> ans = new ArrayList<>();

        while(!queue.isEmpty()){
            int si = queue.size();
            List<Integer> temp = new ArrayList<>();
            for(int i=0; i<si; i++){
                Node tem = queue.remove();
                temp.add(tem.val);

                for(Node nn : tem.children){
                    queue.add(nn);
                }
            }
            ans.add(temp);
        }
        return ans;
    }
}
