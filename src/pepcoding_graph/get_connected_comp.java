package pepcoding_graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class get_connected_comp {
    public static void main(String[] args) {
        HashMap<Integer, HashMap<Integer, Integer>> map = new HashMap<>();
        for(int i=0; i<7; i++){
            map.put(i, new HashMap<>());
        }
        map.get(0).put(1,1);
        map.get(1).put(0,1);

        map.get(3).put(2,1);
        map.get(2).put(3,1);

        map.get(4).put(5,1);
        map.get(4).put(6,1);
        map.get(5).put(4,1);
        map.get(5).put(6,1);
        map.get(6).put(4,1);
        map.get(6).put(5,1);

        HashSet<Integer> visited = new HashSet<>();
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        for(int i=0; i<7; i++){
            if(visited.contains(i)){
                continue;
            }
            ArrayList<Integer> list = new ArrayList<>();
            dfs(i, map, visited, list);
            ans.add(list);
        }

        System.out.println(ans);
    }

    public static void dfs(int src, HashMap<Integer, HashMap<Integer, Integer>> map, HashSet<Integer> visited, ArrayList<Integer> list){

        visited.add(src);
        list.add(src);

        for(int nbrs : map.get(src).keySet()){
            if(!visited.contains(nbrs)){
                dfs(nbrs, map, visited, list);
            }
        }
    }
}
