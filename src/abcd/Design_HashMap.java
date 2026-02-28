package abcd;

import java.util.Arrays;

public class Design_HashMap {
    public static void main(String[] args) {

    }

    class MyHashMap {
        int [] arr2;
        public MyHashMap() {
            arr2 = new int[1000001];
            Arrays.fill(arr2, -1);
        }

        public void put(int key, int value) {
            arr2[key] = value;
        }

        public int get(int key) {
            return arr2[key];
        }

        public void remove(int key) {
            arr2[key] = -1;
        }
    }
}
