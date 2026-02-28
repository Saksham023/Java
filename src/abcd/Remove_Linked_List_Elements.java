package abcd;

public class Remove_Linked_List_Elements {
    public static void main(String[] args) {

    }

    public class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    public ListNode removeElements(ListNode head, int val) {
        if(head==null){
            return null;
        }
        ListNode temp = head;

        while (temp != null && temp.next != null) {
            if (temp.next.val == val) {
                temp.next = temp.next.next;
            }
            else{
                temp = temp.next;
            }
        }

        if(head.val == val){
            return head.next;
        }

        return head;
    }









//    public ListNode removeElements(ListNode head, int val) {
//        if(head==null){
//            return null;
//        }
//        ListNode temp = head;
//        ListNode prev = head;
//        int cou = 0;
//
//        while (temp.next != null){
//            if(temp.val == val){
//                temp.val = temp.next.val;
//                temp.next = temp.next.next;
//            }
//            else{
//                temp = temp.next;
//                if (cou != 0) {
//                    prev = prev.next;
//                }
//            }
//            cou++;
//        }
//        System.out.println(temp.val);
//        System.out.println(prev.val);
//        if(temp.val == val){
//            prev.next = null;
//            if(temp == prev) {
//                return null;
//            }
//        }
//        return head;
//    }
}
