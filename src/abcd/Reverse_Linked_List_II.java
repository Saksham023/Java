package abcd;

public class Reverse_Linked_List_II {
    public static void main(String[] args) {

    }

    public class ListNode {
       int val;
       ListNode next;
       ListNode() {}
       ListNode(int val) { this.val = val; }
       ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public Reverse_Linked_List_II() {
    }

    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode beg;
        ListNode end;
        if(left==1){
            beg = null;
        }
        else{
            int mov = left - 2;
            beg = head;
            for(int i=0; i<mov; i++){
                beg = beg.next;
            }
        }

        ListNode iter = head;
        for(int i=0; i<(left-1); i++){
            iter = iter.next;
        }

        ListNode send = new ListNode();
        ListNode send_head = send;
        send.val = iter.val;

        for(int i=0; i<(right-left); i++){
            send.next = new ListNode();
            send = send.next;
            iter = iter.next;

            send.val = iter.val;
        }

        end = iter.next;

        ListNode mid = reverseList(send_head);
        if(beg==null){
            ListNode mid_itr = mid;
            while (mid_itr.next != null){
                mid_itr = mid_itr.next;
            }
            mid_itr.next = end;
            return mid;
        }
        else{
            beg.next = mid;
            ListNode mid_itr = mid;
            while (mid_itr.next != null){
                mid_itr = mid_itr.next;
            }
            mid_itr.next = end;
            return head;
        }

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


}
