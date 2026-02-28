package abcd;

import java.util.ArrayList;
import java.util.Collections;

public class Partition_List {
    public static void main(String[] args) {

    }

    public class ListNode {
       int val;
       ListNode next;
       ListNode() {}
       ListNode(int val) { this.val = val; }
       ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public ListNode partition(ListNode head, int x) {
        if(head == null){
            return null;
        }
        ListNode temp = new ListNode();
        ListNode prev = temp;
        ListNode ans = temp;
        ListNode t = head;
//        int count = 0;
        while(t != null){
            if(t.val < x){
                temp.val = t.val;
//                count++;
                temp.next = new ListNode();
                prev = temp;
                temp = temp.next;
            }
            t = t.next;
        }
        t = head;
        while(t!=null){
            if(t.val >= x){
                temp.val = t.val;
//                count++;
                temp.next = new ListNode();
                prev = temp;
                temp = temp.next;
            }
            t = t.next;
        }
        prev.next = null;
        return ans;
    }
}
