package abcd;

import java.util.Stack;

public class Add_Two_Numbers_II {
    public class ListNode {
       int val;
       ListNode next;
       ListNode() {}
       ListNode(int val) { this.val = val; }
       ListNode(int val, ListNode next) { this.val = val; this.next = next; }
   }

   public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
       Stack<Integer> s1 = new Stack<>();
       Stack<Integer> s2 = new Stack<>();
       Stack<Integer> s3 = new Stack<>();

       while(l1!=null){
          s1.push(l1.val);
          l1 = l1.next;
       }

       while(l2!=null){
        s2.push(l2.val);
        l2 = l2.next;
       }

       int carry = 0;

       while(!s1.isEmpty() && !s2.isEmpty()){
        int temp = s1.pop() + s2.pop() + carry;
        s3.push(temp%10);
        carry = temp/10;
       }

       while(!s1.isEmpty()){
        int temp = s1.pop() + carry;
        s3.push(temp%10);
        carry = temp/10;
       }

       while(!s2.isEmpty()){
        int temp = s2.pop() + carry;
        s3.push(temp%10);
        carry = temp/10;
       }

       if(carry > 0){
           s3.push(carry);
       }

       ListNode ans = new ListNode();
       ListNode prev = ans;

       while(s3.size() > 1){
        ans.val = s3.pop();
        ans.next = new ListNode();
        ans = ans.next;
       }

       ans.val = s3.pop();

       return prev;
    }
}
