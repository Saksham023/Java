package Lec47;

import Lec44.Linked_List;

public class Qps_LinkedList {
    public static void main(String[] args) throws Exception {
        Linked_List ll = new Linked_List();
        ll.addFirst(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.addLast(5);
        ll.addLast(6);
        ll.addLast(7);
        ll.addLast(8);
        ll.create_Cycle();
//        ll.display();
//        ll.CycleRemoval2();
//        System.out.println(ll.kthfromend(2));
//        System.out.println(ll.FloyedCycledetcion());
//        ll.CycleRemoval2();;
//        ll.FloyedCycleRemoval();
//        System.out.println(ll.FloyedCycledetcion());
//        ll.display();
    }
}
