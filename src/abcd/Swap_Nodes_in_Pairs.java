package abcd;

import Lec7.Function;

public class Swap_Nodes_in_Pairs {
    public static void main(String[] args) {

    }

    public class ListNode {
       int val;
       ListNode next;
       ListNode() {}
       ListNode(int val) { this.val = val; }
       ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public ListNode swapPairs(ListNode head) {
        if(head==null || head.next==null){
            return head;
        }
        ListNode temp = head;
        ListNode temp1 = head.next;

        temp.next = temp1.next;
        temp1.next = temp;
        head = temp1;

        if(head.next.next==null || head.next.next.next==null){
            return head;
        }

        func(head.next, head.next.next, head.next.next.next);

        return head;

    }


    public void func(ListNode pre, ListNode curr, ListNode next){
        pre.next = next;
        curr.next = next.next;
        next.next = curr;

        if(pre.next.next.next==null || pre.next.next.next.next==null){
            return;
        }
        func(pre.next.next, pre.next.next.next, pre.next.next.next.next);
    }
}
