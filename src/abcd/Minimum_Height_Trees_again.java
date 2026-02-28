package abcd;

import java.util.*;

public class Minimum_Height_Trees_again {
    public static void main(String[] args) {

    }

    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        if(n==1){
            List<Integer> ans = new ArrayList<>();
            ans.add(0);
            return ans;
        }

        HashMap<Integer, HashMap<Integer,Integer>> map = new HashMap<>();

        for(int i=0; i<n; i++){
            map.put(i, new HashMap<>());
        }

        for(int i=0; i<edges.length; i++){
            int v1 = edges[i][0];
            int v2 = edges[i][1];

            map.get(v1).put(v2, 0);
            map.get(v2).put(v1, 0);
        }


        LinkedList<Integer> leaves = new LinkedList<>();
        for(int vtx : map.keySet()){
            if(map.get(vtx).size() == 1){
                leaves.add(vtx);
            }
        }


        while (n > 2){
            int size = leaves.size();

            for(int i=0; i<size; i++){
                int vtx = leaves.remove();

                for(int nbrs : map.get(vtx).keySet()){
                    map.get(nbrs).remove(vtx);
                    if(map.get(nbrs).size() == 1){
                        leaves.add(nbrs);
                    }
                }

                map.remove(vtx);
                n--;
            }
        }

        return new ArrayList<>(map.keySet());
    }
}
