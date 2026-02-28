package devrev;

import com.sun.source.tree.Tree;

import java.util.*;
import java.util.HashMap;

public class q111 {
    public static void main(String[] args){
        int [] arr = {1,2,2,3,3,4,4,4,5,5};
        int [] a = func(arr);
        for(int n : a){
            System.out.print(n+"  ");
        }
    }

    public static int[] func(int [] list){
        HashMap<Integer, Integer> indexes = new HashMap<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<list.length; i++){
            if(!indexes.containsKey(list[i])){
                indexes.put(list[i], i);
            }
            map.put(list[i], map.getOrDefault(list[i], 0)+1);
        }

        ArrayList<Pair> freq = new ArrayList<>();
        for(int n : map.keySet()){
            int f = map.get(n);
            freq.add(new Pair(f,n));
        }

        Collections.sort(freq, new Comparator<Pair>() {
            @Override
            public int compare(Pair o1, Pair o2) {
                if(o1.key == o2.key){
                    int idx1 = indexes.get(o1.value);
                    int idx2 = indexes.get(o2.value);

                    return idx1 - idx2;
                }
                else{
                    return o2.key - o1.key;
                }
            }
        });

        int [] arr = new int[list.length];
        int idx = 0;
        for(Pair p : freq){
            int fr = p.key;
            int num = p.value;

            for(int i=0; i<fr; i++){
                arr[idx] = num;
                idx++;
            }
        }
        return arr;
    }

    public static class Pair{
        int key;
        int value;
        public Pair(int key, int value){
            this.key = key;
            this.value = value;
        }
    }
}
