package abcd;

public class Odd_Even_Linked_List {
    public static void main(String[] args) {

    }

    public class ListNode {
       int val;
       ListNode next;
       ListNode() {}
       ListNode(int val) { this.val = val; }
       ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public ListNode oddEvenList(ListNode head) {
        if(head == null){
            return null;
        }
        ListNode odd = new ListNode(-1);
        ListNode even = new ListNode(-1);
        ListNode fir = odd;
        ListNode sec = even;
        boolean is_odd = true;
        while(head != null){
            if(is_odd){
                odd.next = head;
                odd = odd.next;
                is_odd = false;
                head = head.next;
            }
            else{
                even.next = head;
                even = even.next;
                is_odd = true;
                head = head.next;
            }
        }
        even.next = null;
        odd.next = sec.next;
        // ListNode abs = fir;
        // while(fir!=null){
        //     System.out.println(fir.val);
        //     fir = fir.next;
        // }
        return fir.next;
    }
}
