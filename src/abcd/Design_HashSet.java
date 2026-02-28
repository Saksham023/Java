package abcd;

import java.util.ArrayList;
import java.util.Arrays;

public class Design_HashSet {
    public static void main(String[] args) {

    }

    class MyHashSet {
        int [] arr;
        public MyHashSet() {
            arr = new int[1000001];
            Arrays.fill(arr,-1);
        }

        public void add(int key) {
            arr[key] = key;
        }

        public void remove(int key) {
            arr[key] = -1;
        }

        public boolean contains(int key) {
            return arr[key] != -1;
        }
    }


//    class MyHashSet {
//        private ArrayList<Integer> list;
//        public MyHashSet() {
//            list = new ArrayList<>();
//        }
//
//        public void add(int key) {
//            if(!list.contains(key)){
//                list.add(key);
//            }
//        }
//
//        public void remove(int key) {
//            if(list.contains(key)){
//                list.remove((Integer) key);
//            }
//        }
//
//        public boolean contains(int key) {
//            return list.contains(key);
//        }
//    }
}
