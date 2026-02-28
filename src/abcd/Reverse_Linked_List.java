package abcd;

import java.util.Stack;

public class Reverse_Linked_List {
    public static void main(String[] args) {

    }

    public class ListNode {
       int val;
       ListNode next;
       ListNode() {}
       ListNode(int val) { this.val = val; }
       ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;

        while (curr != null){
            if(curr.next == null){
                head = curr;
            }

            ListNode ahead = curr.next;
            curr.next = prev;
            prev = curr;
            curr = ahead;
        }

        return head;
    }





    // has a better solution
//    public ListNode reverseList(ListNode head) {
//        if(head==null || head.next==null){
//            return head;
//        }
//        Stack<ListNode> stack = new Stack<>();
//        while(head != null){
//            stack.push(head);
//            head = head.next;
//        }
//
//        ListNode ans = new ListNode(-1);
//        ListNode re = ans;
//        while(!stack.isEmpty()){
//            ans.next = stack.pop();
//            ans = ans.next;
//        }
//        ans.next = null;
//
//        return re.next;
//    }
}
