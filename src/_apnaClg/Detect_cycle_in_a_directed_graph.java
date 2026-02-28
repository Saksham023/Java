package _apnaClg;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;

public class Detect_cycle_in_a_directed_graph {
    public static void main(String[] args) {

    }

    class Solution {
        public boolean isCyclic(int V, ArrayList<ArrayList<Integer>> adj) {

            HashSet<Integer> visited = new HashSet<>();
            HashSet<Integer> visited_main = new HashSet<>();
            for(int i=0; i<V; i++){
                boolean isCy = func(i, visited, visited_main, adj);
                if(isCy){
                    return true;
                }
            }

            return false;
        }

        public boolean func(int vtx, HashSet<Integer> visited, HashSet<Integer> visited_main,ArrayList<ArrayList<Integer>> adj){
            if(visited.contains(vtx)){
                return true;
            }
            if(visited_main.contains(vtx)){
                return false;
            }

            visited.add(vtx);
            visited_main.add(vtx);
            for(int nbrs : adj.get(vtx)){
                boolean isCy = func(nbrs, visited, visited_main, adj);
                if(isCy){
                    return true;
                }
            }
            visited.remove(vtx);

            return false;
        }
    }
}
