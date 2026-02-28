package abcd;

public class Remove_Nth_Node_From_End_of_List {
    public class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }

    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(n==1){
            ListNode slow = head;
            ListNode fast = head;

            for(int i=0; i<n; i++){
                fast = fast.next;
            }
            if(fast == null){
                return null;
            }
            while(fast.next!=null){
                fast = fast.next;
                slow = slow.next;
            }

            slow.next = null;
            return head;
        }
        ListNode slow = head;
        ListNode fast = head;

        for(int i=0; i<n; i++){
            fast = fast.next;
        }

        while(fast!=null){
            fast = fast.next;
            slow = slow.next;
        }

        slow.val = slow.next.val;
        slow.next = slow.next.next;

        return head;
    }





//    public ListNode removeNthFromEnd(ListNode head, int n) {
//        ListNode temp = head;
//        int size = 0;
//        while(temp!=null){
//            size++;
//            temp = temp.next;
//        }
//        if(n==1){
//            if(size == 1){
//                return null;
//            }
//            temp = head;
//            while(temp.next.next != null){
//                temp = temp.next;
//            }
//            temp.next = null;
//            return head;
//        }
//
//        int it = size-n;
//        temp = head;
//        for(int i=0; i<it; i++){
//            temp = temp.next;
//        }
//
//        temp.val = temp.next.val;
//        temp.next = temp.next.next;
//
//        return head;
//    }
}
