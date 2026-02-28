package abcd;

import java.util.List;

public class Remove_Duplicates_from_Sorted_List_II {
    public static void main(String[] args) {

    }

    public class ListNode {
       int val;
       ListNode next;
       ListNode() {}
       ListNode(int val) { this.val = val; }
       ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public ListNode deleteDuplicates(ListNode head) {
        if(head==null || head.next==null){
            return head;
        }

        ListNode temp = head;

        // checks if we need ot del the first nodes after deleting the rest(after the loop)
        boolean del = false;
        if(head.val == head.next.val){
            del = true;
        }

        while (temp!=null && temp.next!=null && temp.next.next!=null){
            if(temp.next.val == temp.next.next.val){
                int val = temp.next.val;
                ListNode abcd = temp.next;
                while (abcd!=null && abcd.val == val){
                    abcd = abcd.next;
                }
                temp.next = abcd;
            }
            else{
                temp = temp.next;
            }
        }

        if(del){
            int val = head.val;
            ListNode ans = head;

            while (ans!=null && ans.val == val){
                ans = ans.next;
            }

            head = ans;
        }

        return head;


    }











//    public ListNode deleteDuplicates(ListNode head) {
//        if(head==null || head.next==null){
//            return head;
//        }
//        ListNode temp = head;
//        boolean del = false;
//        while(temp.next != null){
//            if(temp.val == temp.next.val){
//                temp.next = temp.next.next;
//                del = true;
//            }
//            else{
//                if(del){
//                    temp.val = temp.next.val;
//                    temp.next = temp.next.next;
//                    del = false;
//                }
//                else{
//                    temp = temp.next;
//                }
//            }
//        }
//        if(del){
//            if(head.next == null){
//                return null;
//            }
//            ListNode abc = head;
//            while(abc.next.next != null){
//                abc = abc.next;
//            }
//            abc.next = null;
//        }
//        return head;
//    }
}
