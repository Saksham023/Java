package Lec47;

import java.util.LinkedList;

public class Linked_list_java {
    public static void main(String[] args) {
        LinkedList<Integer> ll = new LinkedList<>();
        ll.add(2); // last add
        ll.add(3);
        System.out.println(ll);
        ll.addLast(4);
        ll.addFirst(1);
        System.out.println(ll);
//        System.out.println(ll.remove()); // first remove
//        System.out.println(ll.removeLast());
        System.out.println(ll.removeFirst());
    }
}
