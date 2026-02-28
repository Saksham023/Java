package abcd;

import java.util.Arrays;

public class Construct_Binary_Tree_from_Preorder_and_Inorder_Traversal {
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



    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return func(preorder, 0, preorder.length-1, inorder, 0, inorder.length-1);
    }

    public TreeNode func(int [] pre, int plo, int phi, int [] ino, int ilo, int ihi){
        if(plo>phi || ilo>ihi){
            return null;
        }

        TreeNode nn = new TreeNode();
        nn.val = pre[plo];
        int idx = search(ino, pre[plo]);
        int size = idx - ilo;

        nn.left = func(pre, plo+1, plo+size, ino, ilo, idx-1);
        nn.right = func(pre, plo+size+1, phi, ino, idx+1, ihi);

        return nn;
    }

    public int search(int [] arr, int key){
        for(int i=0; i<arr.length; i++){
            if(arr[i] == key){
                return i;
            }
        }

        return -1;
    }




}
