package _apnaClg;

public class q {
    public static void main(String[] args) {
        Node n1 = new Node(17);
        Node n2 = new Node(15);
        Node n3 = new Node(8);
        Node n4 = new Node(9);
        Node n5 = new Node(2);
        Node n6 = new Node(4);
        Node n7 = new Node(6);
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;
        n5.next = n6;
        n6.next = n7;
        n7.next = null;

        Solution sol = new Solution();
        Node nn = sol.divide(7, n1);
        while(nn!=null){
            System.out.println(nn.data);
            nn = nn.next;
        }
    }

    public static class Node{
        int data;
        Node next;

        Node(int x){
            data = x;
            next = null;
        }
    }


    public static class Solution{
        public static Node divide(int N, Node head){
            // code here
            Node head_copy = new Node(-1);
            Node itr = head_copy;
            Node even = even(head);
            Node odd = odd(head);
            System.out.println('*');

            Node ans = even;
            Node temp = ans;
            System.out.println('*');

            while(temp.next != null){
                temp = temp.next;
            }

            temp.next = odd;

            return ans;
        }

        public static Node even(Node head){
            Node temp = new Node(-1);
            Node temp_head = temp;
            Node itr = head;

            while(itr != null){
                if(itr.data%2==0){
                    temp.next = itr;
                    temp = temp.next;
                    itr = itr.next;
                }
                else{
                    itr = itr.next;
                }
            }

            temp.next = null;
            return temp_head.next;
        }

        public static Node odd(Node head){
            Node temp = new Node(-1);
            Node temp_head = temp;
            Node itr = head;

            while(itr != null){
                if(itr.data%2==1){
                    System.out.println(itr.data);
                    temp.next = itr;
                    temp = temp.next;
                    itr = itr.next;
                }
                else{
                    itr = itr.next;
                }
            }
            temp.next = null;

            return temp_head.next;
        }

    }
}
