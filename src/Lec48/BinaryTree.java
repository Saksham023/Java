package Lec48;

import java.util.LinkedList;
import java.util.Scanner;
import java.util.Stack;

public class BinaryTree {
    Scanner sc = new Scanner(System.in);
    public class Node{
        int data;
        Node left;
        Node right;
    }

    private Node root;

    BinaryTree(){
        this.root = Create_Node(null,false); // can also pass true
    }

    private Node Create_Node(Node parent, boolean ilc){ // ilc = is left child
        if(parent == null){
            System.out.println("Enter root node data");
        }
        else if(ilc){
            System.out.println("Enter data for left child of "+parent.data);
        }
        else{
            System.out.println("Enter data for right child of "+parent.data);
        }
        int item = sc.nextInt();
        Node nn = new Node();
        nn.data = item;
        System.out.println("has left child ? "+nn.data);
        boolean lc = sc.nextBoolean(); // left child
        if(lc){
            nn.left = Create_Node(nn,true);
        }
        System.out.println("has right child ? "+nn.data);
        boolean rc = sc.nextBoolean(); // right child
        if(rc){
            nn.right = Create_Node(nn,false);
        }
        return nn;
    }

    public void Display(){
        Display(this.root);
    }

    private void Display(Node nn){
        if(nn==null){
            return;
        }
        String str = ""+nn.data;
        if(nn.left != null){
            str = nn.left.data+"<--"+str;
        }
        else{
            str = ".<--"+str;
        }

        str+="-->";
        if(nn.right != null){
            str += nn.right.data;
        }
        else{
            str+=".";
        }
        System.out.println(str);
        Display(nn.left);
        Display(nn.right);
    }
    
    public boolean find(int item){
        return find(this.root, item);
    }

    private boolean find(Node node, int item) {
        if(node==null){
            return false;
        }
        if(node.data == item){
            return true;
        }
        if(find(node.left, item)){
            return true;
        }
        if(find(node.right, item)){
            return true;
        }
        return false;

//        boolean lans = find(node.left, item);
//        boolean rans = find(node.right, item);
//        return lans || rans;
    }

    public int min(){
        return min(this.root);
    }

    private int min(Node node) {
        if(node == null){
            return Integer.MAX_VALUE;
        }

        int left_min = min(node.left);
        int right_min = min(node.right);
        int data = node.data;

        return Math.min(left_min, Math.min(right_min, data));
    }

    public int size(){
        return size(this.root);
    }

    private int size(Node node) {
        if(node==null){
            return 0;
        }
        int left_count = size(node.left);
        int right_count = size(node.right);
        return left_count+right_count+1;
    }

    public int height(){
        return height(this.root);
    }

    private int height(Node node) {
        if(node == null){
            return -1;
        }
        int lh = height(node.left);
        int rh = height(node.right);
        return Math.max(lh,rh)+1;
    }

    public void PreOrder() {
        PreOrder(this.root);
        System.out.println();

    }

    private void PreOrder(Node node) {
        if (node == null) {
            return;
        }
        System.out.print(node.data + " ");
        PreOrder(node.left);
        PreOrder(node.right);

    }

    public void PostOrder() {
        PostOrder(this.root);
        System.out.println();
    }

    private void PostOrder(Node node) {
        if (node == null) {
            return;
        }

        PostOrder(node.left);
        PostOrder(node.right);
        System.out.print(node.data + " ");
    }

    public void IntOrder() {
        InOrder(this.root);
        System.out.println();

    }

    private void InOrder(Node node) {
        if (node == null) {
            return;
        }

        InOrder(node.left);
        System.out.print(node.data + " ");
        InOrder(node.right);
    }

    public void levelOrder() {
        LinkedList<Node> queue = new LinkedList<>();
        queue.add(this.root);

        while (!queue.isEmpty()) {
            Node rn = queue.remove();
            System.out.print(rn.data + " ");
            if (rn.left != null) {
                queue.add(rn.left);
            }
            if (rn.right != null) {
                queue.add(rn.right);
            }
        }
    }

    public void levelOrderLinewise() {
        LinkedList<Node> queue = new LinkedList<>();
        LinkedList<Node> helper = new LinkedList<>();
        queue.add(this.root);

        while (!queue.isEmpty()) {
            Node rn = queue.remove();
            System.out.print(rn.data + " ");

            if (rn.left != null) {
                helper.add(rn.left);
            }
            if (rn.right != null) {
                helper.add(rn.right);

            }
            if (queue.isEmpty()) {
                System.out.println();
                queue = helper;
                helper = new LinkedList<>();

            }
        }
    }

    public void levelOrderLinewisezigzag() {
        Stack<Node> pri = new Stack<>();
        Stack<Node> helper = new Stack<>();
        pri.push(this.root);
        int count = 0;

        while (!pri.isEmpty()) {
            Node rn = pri.pop();
            System.out.print(rn.data + " ");
            if(count%2==0){
                if (rn.left != null) {
                    helper.push(rn.left);
                }
                if (rn.right != null) {
                    helper.push(rn.right);
                }
            }
            else{
                if (rn.right != null) {
                    helper.push(rn.right);
                }
                if (rn.left != null) {
                    helper.push(rn.left);
                }
            }

            if (pri.isEmpty()) {
                System.out.println();
                count++;
                pri = helper;
                helper = new Stack<>();

            }
        }
    }

    public void levelOrderLinewiseMY() {
        LinkedList<Node> queue = new LinkedList<>();
        queue.add(this.root);
        int count = 0, cut = 1;
        while (!queue.isEmpty()) {
            if(count == cut){
                System.out.println();
                count=0;
                cut*=2;
            }
            Node rn = queue.remove();
            if(rn==null){
                count++;
                continue;
            }
            System.out.print(rn.data + " ");
            count++;
            queue.add(rn.left);
            queue.add(rn.right);
        }
    }
}
