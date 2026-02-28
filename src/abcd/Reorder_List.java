package abcd;

import javax.xml.transform.Source;
import java.util.Stack;

public class Reorder_List {
    public static void main(String[] args) {

    }

    public class ListNode {
       int val;
       ListNode next;
       ListNode() {}
       ListNode(int val) { this.val = val; }
       ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }


    public void reorderList(ListNode head) {
        if(head.next==null){
            return;
        }
        ListNode temp = new ListNode();
        ListNode prev = null;
        ListNode temp_head = temp;
        ListNode head_itr = head;
//        boolean save = true;
        while (head_itr!=null){
            temp.val = head_itr.val;
            temp.next = new ListNode();
            prev = temp;
            temp = temp.next;
            head_itr = head_itr.next;
        }
        prev.next = null;
        ListNode reversed = rev(temp_head);

        ListNode ans;
        int size = size(reversed);
        System.out.println(size);

        int count =1;

        ListNode head_temp = head.next;
        ListNode head_ans = head;

        while (count < size){
            if(count%2==1){
                head.next = reversed;
                head = head.next;
                reversed = reversed.next;
            }
            else{
                head.next = head_temp;
                head = head.next;
                head_temp = head_temp.next;
            }
            count++;
        }

        head.next = null;

    }

    public int size(ListNode root){
        int ans = 0;
        while (root!=null){
            ans++;
            root = root.next;
        }

        return ans;
    }

    public ListNode rev(ListNode root){
        ListNode prev = null;
        ListNode curr = root;

        while (curr != null){
            if(curr.next==null){
                root = curr;
            }
            ListNode ahead = curr.next;
            curr.next = prev;
            prev = curr;
            curr = ahead;
        }

        return root;
    }













    // Solution can be improved by optimisizing the reverse list function
//    public void reorderList(ListNode head) {
//        ListNode mid = return_mid(head);
//        ListNode mid_next = mid.next;
//        mid.next = null;
//        mid_next = reverseList(mid_next);
//        ListNode ans = new ListNode(-1);
//        ListNode re = ans;
//        boolean is_head = true;
//        ListNode t1 = head;
//        ListNode t2 = mid_next;
//        while(t1!=null){
//            System.out.print(t1.val + " ");
//            t1 = t1.next;
//        }
//        System.out.println();
//        while(t2!=null){
//            System.out.print(t2.val + " ");
//            t2 = t2.next;
//        }
//        while(head!=null && mid_next!=null){
//            if(is_head){
//                ans.next = head;
//                System.out.println(head.val);
//                ans = ans.next;
//                is_head = false;
//                head = head.next;
//                System.out.println(head.val);
//            }
//            else{
//                ans.next = mid_next;
//                ans = ans.next;
//                is_head = true;
//                mid_next = mid.next;
//            }
//        }
////        System.out.println(head.val);
//        if(head==null){
//            System.out.println("*");
//            ans.next = mid_next;
//        }
//        else {
//            ans.next = head;
//        }
//        head = re.next;
//    }
//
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
//
//    public ListNode return_mid(ListNode head){
//        ListNode slow = head;
//        ListNode fast = head;
//
//        while(fast.next!=null && fast.next.next!=null){
//            slow = slow.next;
//            fast= fast.next.next;
//        }
//
//        return slow;
//    }
}
