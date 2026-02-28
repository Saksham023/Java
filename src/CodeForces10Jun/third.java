package CodeForces10Jun;

import java.util.ArrayList;
import java.util.Scanner;

public class third {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        while (t-- > 0){
            int n = sc.nextInt();
            Node root = new Node(1);
            Node r = new Node(0);
            boolean put = true;
            for(int i=1; i<n; i++){
                int n1 = sc.nextInt();
                int n2 = sc.nextInt();
                Node par;
                Node child;

                if(n2==1){
                    child = findNode(n1, r);
                    par = root;
                }
                else if(n1==1){
                    par = root;
                    child = findNode(n2, r);
                }
                else{
                    par = findNode(n1, r);
                    child = findNode(n2, r);
                }
                if(child==null){
                    child = new Node(n2);
                }
                if(par==null){
                    par = new Node(n1);
                }
                if(par.left == null){
                    par.left =child;
                }
                else{
                    par.right = child;
                }

                if (put){
                    r.left = par;
                    put = false;
                }
            }

            System.out.println(func(root, children(root)));

        }

    }

    public static int func(Node root, int chi){
//        System.out.println(root.data);
        if(root==null){
            return 0;
        }
        if(root.right == null && root.left == null){
            return 0;
        }

        Node left = root.left;
        Node right = root.right;
//        System.out.println(left.data);
        int ans = 0;
        if(left==null){
            int ri_num = children(right);
            return ri_num;
        }
        if(right==null){
//            System.out.println(left.data);
            return children(left);
        }

        int le_num = children(left);
        int ri_num = chi - le_num - 2;
//        int ri_num = children(right);
        int le_ht = height(left);
        int ri_ht = height(right);

        if(ri_num > le_num){
            if(ri_ht <= le_ht){
                ans += ri_num;
                ans += func(root.left, le_num);
            }
            else {
                int n1 = ri_num;
                n1 += func(root.left, le_num);
                int n2 = le_num;
                n2 += func(root.right, ri_num);
                ans = Math.max(n1, n2);
            }
        }
        else if(le_num > ri_num){
            if(le_ht <= ri_ht){
                ans += le_num;
                ans += func(root.right, ri_num);
            }
            else {
                int n1 = ri_num;
                n1 += func(root.left, le_num);
                int n2 = le_num;
                n2 += func(root.right, ri_num);
                ans = Math.max(n1, n2);
            }
        }
        else{
            if(le_ht <= ri_ht){
                ans += le_num;
                ans += func(root.right, ri_num);
            }
            else{
                ans += ri_num;
                ans += func(root.left, le_num);
            }
        }
        return ans;
    }

    public static int children(Node root){
        if(root==null){
            return -1;
        }
        return (2+children(root.right)+children(root.left));
    }

    public static int height(Node root){
        if(root==null){
            return -1;
        }

        int left = height(root.left);
        int right = height(root.right);

        return Math.max(left, right) + 1;
    }

    public static Node findNode(int n, Node root){
        if(root==null){
            return null;
        }
        if(root.data == n){
            return root;
        }

        Node right = findNode(n, root.right);
        Node left = findNode(n, root.left);
        if(right!=null){
            return right;
        }
        return left;
    }

    public static class Node{
        int data;
        Node left;
        Node right;
//        Node parent;
        boolean infect;
        public Node(int data){
            //Assign data to the new node, set left and right children to null
            this.data = data;
            this.left = null;
            this.right = null;
//            this.parent = null;
            this.infect = false;
        }
    }
}
