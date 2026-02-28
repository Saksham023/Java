package Lec45;

import Lec44.Linked_List;

public class LinkedList_Qps {
    public static void main(String[] args) throws Exception {
        Linked_List ll = new Linked_List();
        ll.addFirst(1);
        ll.addFirst(2);
        ll.addFirst(3);
        ll.addLast(4);
//        ll.addFirst(5);
        ll.addLast(6);
//        ll.AddatIndex(4, 90);
//        ll.AddatIndex(2, 100);
        ll.display();
        ll.dataReverseI();
        ll.display();
//        ll.PointerReverseI();
//        ll.PointerReverseRecursive();
        //ll.DataReverseRecursive();
//        ll.display();
//        System.out.println(ll.mid());
    }
}
