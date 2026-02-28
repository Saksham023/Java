package abcd;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;

public class Find_if_Path_Exists_in_Graph {
    public static void main(String[] args) {

    }

    public boolean validPath(int n, int[][] edges, int source, int destination) {
        HashMap<Integer, HashMap<Integer, Integer>> map = new HashMap<>();
        for(int i=0; i<n; i++){
            map.put(i, new HashMap<>());
        }

        for (int[] edge : edges) {
            map.get(edge[0]).put(edge[1], 1);
            map.get(edge[1]).put(edge[0], 1);
        }

        HashSet<Integer> visited = new HashSet<>();
        LinkedList<Integer> q = new LinkedList<>();

        q.add(source);

        while(!q.isEmpty()){
            int temp = q.remove();

            if(visited.contains(temp)){
                continue;
            }

            if(temp == destination){
                return true;
            }

            visited.add(temp);
            for(int nbrs : map.get(temp).keySet()){
                if(!visited.contains(nbrs)){
                    q.add(nbrs);
                }
            }
        }
        return false;
    }
}
