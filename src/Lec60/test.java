package Lec60;

import java.util.*;

public class test {
    public void main() {
        Solution s = new Solution();
        int [][] edges = {{0,1},{1,2},{2,3},{1,3},{1,4}};

        System.out.println(s.validTree(5, edges));

    }

    public class Solution {
        /**
         * @param n: An integer
         * @param edges: a list of undirected edges
         * @return: true if it's a valid tree, or false
         */
        public boolean validTree(int n, int[][] edges) {
            // write your code here
            HashMap<Integer, HashSet<Integer>> map = new HashMap<>();
            for(int i=0; i<n; i++){
                map.put(i, new HashSet<>());
            }

            for(int [] a : edges){
                int from = a[0];
                int to = a[1];
                if(from == to){
                    return false;
                }
                HashSet<Integer> set = map.get(from);
                set.add(to);
                set = map.get(to);
                set.add(from);
            }

            return func(map);
        }

        public boolean func(HashMap<Integer, HashSet<Integer>> map){
            HashSet<Integer> visited = new HashSet<>();
            Queue<Integer> q = new LinkedList<>();
            int count = 0;

            for(int src : map.keySet()){
                if(visited.contains(src)){
                    continue;
                }
                count++;
                q.add(src);

                while(!q.isEmpty()){
                    int temp = q.remove();

                    if(visited.contains(temp)){
                        return false;
                    }

                    visited.add(temp);

                    for(int nbrs : map.get(temp)){
                        if(!visited.contains(nbrs)){
                            q.add(nbrs);
                        }
                    }
                }
            }

            return count == 1;
        }
    }

}
