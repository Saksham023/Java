package abcd;

import java.util.LinkedList;
import java.util.List;

public class Design_Linked_List {
    public static void main(String[] args) {

    }

    class MyLinkedList {
        LinkedList<Integer> list;

        public MyLinkedList() {
            list = new LinkedList<>();
        }

        public int get(int index) {
            if(index < list.size()){
                return list.get(index);
            }
            return -1;
        }

        public void addAtHead(int val) {
            list.addFirst(val);;
        }

        public void addAtTail(int val) {
            list.addLast(val);
        }

        public void addAtIndex(int index, int val) {
            if(index <= list.size()){
                list.add(index, val);
            }
        }

        public void deleteAtIndex(int index) {
            if(index < list.size()){
                list.remove(index);
            }
        }
    }
}
