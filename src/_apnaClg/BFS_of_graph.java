package _apnaClg;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;

public class BFS_of_graph {
    public static void main(String[] args) {

    }


    class Solution {
        public ArrayList<Integer> bfsOfGraph(int V, ArrayList<ArrayList<Integer>> adj) {
            ArrayList<Integer> list = new ArrayList<>();

            LinkedList<Integer> q = new LinkedList<>();
            HashSet<Integer> visited = new HashSet<>();

            q.add(0);

            while (!q.isEmpty()){
                int temp = q.remove();

                if(visited.contains(temp)){
                    continue;
                }

                visited.add(temp);
                list.add(temp);

                for(int nbrs : adj.get(temp)){
                    if(!visited.contains(nbrs)){
                        q.add(nbrs);
                    }
                }
            }

            return list;
        }
    }
}
