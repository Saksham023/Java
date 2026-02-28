package abcd;

public class Rotate_List {
    public static void main(String[] args) {

    }

    public class ListNode {
       int val;
       ListNode next;
       ListNode() {}
       ListNode(int val) { this.val = val; }
       ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null || k<=0){
            return head;
        }
        ListNode temp = head;
        int size = 1;
        while(temp.next != null){
            size++;
            temp = temp.next;
        }

        temp.next = head;
        int fi = size - (k%size);

        for(int i=0; i<fi; i++){
            temp = temp.next;
            head = head.next;
        }

        temp.next = null;

        return head;
    }


    // Slower
//    public ListNode rotateRight(ListNode head, int k) {
//        ListNode temp = head;
//        int size = 0;
//        while(temp != null){
//            size++;
//            temp = temp.next;
//        }
//
//        if(size == 0){
//            return head;
//        }
//
//        int fi = k%size;
//        System.out.println(fi);
//        for(int i=0; i<k; i++){
//            head = rotate(head);
//        }
//
//        return head;
//    }
//
//    public ListNode rotate(ListNode head){
//        ListNode temp = head;
//        int pre = temp.val;
//        temp = temp.next;
//        while(temp != null){
//            int a = temp.val;
//            temp.val = pre;
//            pre = a;
//            temp = temp.next;
//        }
//        head.val = pre;
//        return head;
//    }
}
