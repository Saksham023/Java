package abcd;

public class Construct_Binary_Search_Tree_from_Preorder_Traversal {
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

    public TreeNode bstFromPreorder(int[] preorder) {
        return func(preorder, 0, preorder.length-1);
    }

    public TreeNode func(int [] arr, int si, int ei){
        if(si > ei){
            return null;
        }

        TreeNode node = new TreeNode(arr[si]);
        int idx = ei+1;
        for(int i = si+1; i<=ei; i++){
            if(arr[i] > arr[si]){
                idx = i;
                break;
            }
        }
        node.left = func(arr, si+1, idx-1);
        node.right = func(arr, idx, ei);
        return node;
    }
}
