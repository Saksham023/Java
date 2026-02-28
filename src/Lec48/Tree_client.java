package Lec48;

import java.util.LinkedList;

public class Tree_client {
    public static void main(String[] args) {
        BinaryTree bt = new BinaryTree();
        bt.Display();
//        10 true 20 true 30 false true 50 false false true 60 false false true 70 true 90 false false true 110 false false
//        System.out.println(bt.find(65));
//        System.out.println(bt.min());
//        System.out.println(bt.size());
//        bt.levelOrder();
        bt.levelOrderLinewiseMY();
//        bt.levelOrderLinewisezigzag();
    }
}
