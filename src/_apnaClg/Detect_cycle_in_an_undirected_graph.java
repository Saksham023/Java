package _apnaClg;

import java.util.ArrayList;
import java.util.HashSet;

public class Detect_cycle_in_an_undirected_graph {
    public static void main(String[] args) {

    }

    class Solution {
        public boolean isCycle(int V, ArrayList<ArrayList<Integer>> adj) {
            HashSet<Integer> visited = new HashSet<>();
            HashSet<Integer> visited_main = new HashSet<>();
            for(int i=0; i<V; i++){
                if(visited_main.contains(i)){
                    continue;
                }
                boolean a = func(i, visited, visited_main,adj);
                if(a){
                    return true;
                }
            }

            return false;
        }


        public boolean func(int vtx, HashSet<Integer> visited, HashSet<Integer> visited_main, ArrayList<ArrayList<Integer>> adj){
            if(visited_main.contains(vtx)){
                return true;
            }

            visited.add(vtx);
            visited_main.add(vtx);
            for(int nbrs : adj.get(vtx)){
                if(!visited.contains(nbrs)){
                    boolean a = func(nbrs, visited, visited_main,adj);
                    if(a){
                        return true;
                    }
                }
            }
            visited.remove(vtx);

            return false;
        }
    }
}
