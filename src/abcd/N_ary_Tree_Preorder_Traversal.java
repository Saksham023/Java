package abcd;

import java.util.ArrayList;
import java.util.List;

public class N_ary_Tree_Preorder_Traversal {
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

    public List<Integer> preorder(Node root) {
        List<Integer> ans = new ArrayList<>();
        func(root, ans);
        return ans;
    }

    public void func(Node root, List<Integer> list){
        if(root==null){
            return;
        }
        list.add(root.val);
        for(Node nn : root.children){
            func(nn, list);;
        }
    }
}
