package abcd;

import Lec41.P;

import java.util.*;

public class Minimum_Height_Trees {
    public static void main(String[] args) {

    }

    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        HashMap<Integer, HashMap<Integer, Integer>> map = new HashMap<>();
        for(int i=0; i<n; i++){
            map.put(i, new HashMap<>());
        }
        List<Integer> ans = new ArrayList<>();
        if(n<=0){
            return ans;
        }
        if(n==1){
            ans.add(0);
            return ans;
        }

        for (int[] edge : edges) {
            map.get(edge[0]).put(edge[1], 1);
            map.get(edge[1]).put(edge[0], 1);
        }

        LinkedList<Integer> q = new LinkedList<>();
        for(int vtx : map.keySet()){
            if(map.get(vtx).size() == 1){
                q.add(vtx);
            }
        }

        while(n > 2){
            int size = q.size();
            n -= size;
            while(size > 0){
                int temp = q.remove();
                for(int nbrs : map.get(temp).keySet()){
                    map.get(nbrs).remove(temp);
                    if(map.get(nbrs).size() == 1){
                        q.add(nbrs);
                    }
                }
                map.remove(temp);
                size--;
            }
        }

        ans.addAll(q);
        return ans;
    }


    // TLE
//    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
//        HashMap<Integer, HashMap<Integer, Integer>> map = new HashMap<>();
//        TreeMap<Integer, List<Integer>> height = new TreeMap<>();
//        for(int i=0; i<n; i++){
//            map.put(i, new HashMap<>());
//        }
//
//        for (int[] edge : edges) {
//            map.get(edge[0]).put(edge[1], 1);
//            map.get(edge[1]).put(edge[0], 1);
//        }
//        int last = 0;
//        while(map.size() > 2){
//            ArrayList<Integer> rem = new ArrayList<>();
//            for(int vtx : map.keySet()){
//                if(map.get(vtx).size() == 1){
//                    rem.add(vtx);
//                }
//            }
//            for(int vtx : rem){
//                for(int nbrs : map.get(vtx).keySet()){
//                    map.get(nbrs).remove(vtx);
//                }
//                map.remove(vtx);
//            }
//            last = map.size();
//        }
//
//        return new ArrayList<>(map.keySet());
//    }



    // TLE
//    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
//        HashMap<Integer, HashMap<Integer, Integer>> map = new HashMap<>();
//        TreeMap<Integer, List<Integer>> height = new TreeMap<>();
//        for(int i=0; i<n; i++){
//            map.put(i, new HashMap<>());
//        }
//
//        for (int[] edge : edges) {
//            map.get(edge[0]).put(edge[1], 1);
//            map.get(edge[1]).put(edge[0], 1);
//        }
//
//
//        for(int i=0; i<n; i++){
//            HashSet<Integer> visited = new HashSet<>();
//            LinkedList<pair> q = new LinkedList<>();
//            q.add(new pair(i, 0));
//            int max_ht = 0;
//
//            while (!q.isEmpty()){
//                pair temp = q.remove();
//
//                if(visited.contains(temp.vtx)){
//                    continue;
//                }
//
//                if(temp.ht > max_ht){
//                    max_ht = temp.ht;
//                }
//
//                visited.add(temp.vtx);
//
//                for(int nbrs : map.get(temp.vtx).keySet()){
//                    if(!visited.contains(nbrs)){
//                        q.add(new pair(nbrs, temp.ht + 1));
//                    }
//                }
//            }
//            if(height.containsKey(max_ht)){
//                height.get(max_ht).add(i);
//            }
//            else{
//                List<Integer> abc = new ArrayList<>();
//                abc.add(i);
//                height.put(max_ht, abc);
//            }
//        }
//        return height.get(height.firstKey());
//
//    }
//
//    public static class pair{
//        int vtx;
//        int ht;
//        pair(int v, int h){
//            vtx = v;
//            ht = h;
//        }
//    }
}
