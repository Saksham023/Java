package _apnaClg;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Stack;

public class DFS_of_Graph {
    public static void main(String[] args) {

    }

    class Solution {
        // Function to return a list containing the DFS traversal of the graph.
        public ArrayList<Integer> dfsOfGraph(int V, ArrayList<ArrayList<Integer>> adj) {
            System.out.println(adj.get(0));
            System.out.println(adj.get(1));
            System.out.println(adj.get(2));
            System.out.println(adj.get(3));
            System.out.println(adj.get(4));
            ArrayList<Integer> list = new ArrayList<>();
            HashSet<Integer> visited = new HashSet<>();

            Stack<Integer> st = new Stack<>();
            st.add(0);

            while (!st.isEmpty()){
                int temp = st.pop();

                if(visited.contains(temp)){
                    continue;
                }

                visited.add(temp);
                list.add(temp);

                Collections.reverse(adj.get(temp));
                for(int nbrs : adj.get(temp)){
                    if(!visited.contains(nbrs)){
                        st.push(nbrs);
                    }
                }
            }

            return list;
        }
    }
}
