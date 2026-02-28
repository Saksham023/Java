package abcd;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Populating_Next_Right_Pointers_in_Each_Node_II {
    public static void main(String[] args) {

    }

    class Node {
        public int val;
        public Node left;
        public Node right;
        public Node next;

        public Node() {}

        public Node(int _val) {
            val = _val;
        }

        public Node(int _val, Node _left, Node _right, Node _next) {
            val = _val;
            left = _left;
            right = _right;
            next = _next;
        }
    }

    public Node connect(Node root) {
        if(root == null){
            return null;
        }
        func(root);
        return root;
    }

    public void func(Node root){
        LinkedList<Node> queue = new LinkedList<>();
        LinkedList<Node> helper = new LinkedList<>();
        queue.add(root);

        while(!queue.isEmpty()){
            Node temp = queue.remove();
            temp.next = queue.peek();

            if(temp.left != null){
                helper.add(temp.left);
            }
            if(temp.right != null){
                helper.add(temp.right);
            }

            if(queue.isEmpty()){
                queue = helper;
                helper = new LinkedList<>();
            }
        }
    }





//    public Node connect(Node root) {
//        if(root == null){
//            return null;
//        }
//        ArrayList<LinkedList<Node>> list = new ArrayList<>();
//        func(root, list);
//        for(int i=0; i<list.size(); i++){
//            LinkedList<Node> temp = list.get(i);
//            while(!temp.isEmpty()){
//                Node tem = temp.remove();
//                tem.next = temp.peek();
//            }
//        }
//        return root;
//    }
//
//    public void func(Node root, ArrayList<LinkedList<Node>> list){
//        LinkedList<Node> pri_queue = new LinkedList<>();
//        LinkedList<Node> helper = new LinkedList<>();
//
//        pri_queue.add(root);
//        list.add(new LinkedList<>(pri_queue));
//
//        while(!pri_queue.isEmpty()){
//            Node temp = pri_queue.remove();
//            if(temp.left != null){
//                helper.add(temp.left);
//            }
//            if(temp.right != null){
//                helper.add(temp.right);
//            }
//
//            if(pri_queue.isEmpty()){
//                pri_queue = helper;
//                if(helper.size() > 0){
//                    list.add(new LinkedList<>(pri_queue));
//                }
//                helper = new LinkedList<>();
//            }
//        }
//
//    }
}