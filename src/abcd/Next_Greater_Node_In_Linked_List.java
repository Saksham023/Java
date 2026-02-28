package abcd;

import java.util.ArrayList;
import java.util.Stack;

public class Next_Greater_Node_In_Linked_List {
    public static void main(String[] args) {

    }


    public class ListNode {
       int val;
       ListNode next;
       ListNode() {}
       ListNode(int val) { this.val = val; }
       ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    class Solution {
        public int[] nextLargerNodes(ListNode head) {
            ArrayList<Integer> list = new ArrayList<>();
            while (head != null){
                list.add(head.val);
                head = head.next;
            }

            return func(list);
        }

        public int [] func(ArrayList<Integer> arr){
            Stack<Integer> stack = new Stack<>();
            int [] ans = new int[arr.size()];

            for(int i=0; i<arr.size(); i++){
                while (!stack.isEmpty() && arr.get(stack.peek()) < arr.get(i)){
                    int idx = stack.pop();
                    ans[idx] = arr.get(i);
                }

                stack.push(i);
            }

            return ans;
        }
    }
}
