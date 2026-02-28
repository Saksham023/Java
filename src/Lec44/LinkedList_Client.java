package Lec44;

public class LinkedList_Client {
    public static void main(String[] args) throws Exception {
        Linked_List ll = new Linked_List();
        ll.addFirst(1);
        ll.addFirst(2);
        ll.addFirst(3);
        ll.display();
        ll.addLast(4);
        ll.addFirst(5);
        ll.addLast(6);
        ll.display();
        ll.AddatIndex(3,90);
        ll.display();
        System.out.println(ll.GetFirst());
    }
}
