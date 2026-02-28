package abcd;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Intersection_of_Two_Arrays {
    public static void main(String[] args) {

    }

    public int[] intersection(int[] arr1, int[] arr2) {

        HashSet<Integer> set = new HashSet<>();

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr1.length; i++) {
            map.put(arr1[i], map.getOrDefault(arr1[i], 0) + 1);
        }

        for (int i = 0; i < arr2.length; i++) {
            if (map.containsKey(arr2[i]) && map.get(arr2[i]) > 0) {
                set.add(arr2[i]);
                map.put(arr2[i], map.get(arr2[i]) - 1);
            }

        }
        int [] ans = new int [set.size()];
        int i=0;
        for (int num : set) {
            ans[i]=num;
            i++;
        }
        return ans;
    }
}
