package abcd;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;

public class Redundant_Connection {
    public static void main(String[] args) {

    }

    class Solution {
        public int[] findRedundantConnection(int[][] edges) {
            Dis_set set = new Dis_set();
            for(int i=1; i<edges.length; i++){
                set.create(i);
            }

            for(int i=0; i<edges.length; i++){
                int v1 = edges[i][0];
                int v2 = edges[i][1];

                if(set.find(v1) == set.find(v2)){
                    return edges[i];
                }
                else{
                    set.union(v1, v2);
                }
            }

            return new int[2];
        }

        public class Dis_set{
            public class Node{
                int vtx;
                int rank;
                Node parent;

//                public Node(int vtx, int rank, Node parent){
//                    this.vtx = vtx;
//                    this.rank = rank;
//                    this.parent = parent;
//                }
            }

            HashMap<Integer, Node> map = new HashMap<>();

            public void create(int vtx){
                Node nn = new Node();
                nn.vtx = vtx;
                nn.rank = 0;
                nn.parent = nn;
                map.put(vtx, nn);
            }

            public int find(int vtx){
                Node nn = find(map.get(vtx));
                return nn.vtx;
            }

            public Node find(Node nn){
                System.out.println(nn.vtx);
                if(nn.parent == nn){
                    return nn;
                }

                return find(nn.parent);
            }

            public void union(int v1, int v2){
                Node n1 = map.get(v1);
                Node n2 = map.get(v2);

                Node p1 = this.find(n1);
                Node p2 = this.find(n2);

                if(p1.rank == p2.rank){
                    p1.parent = p2;
                    p2.rank++;
                }
                else if(p1.rank > p2.rank){
                    p2.parent = p1;
                }
                else{
                    p1.parent = p2;
                }
            }
        }
    }

















//    class Solution {
//        public int[] findRedundantConnection(int[][] edges) {
//            HashMap<Integer, HashMap<Integer, Integer>> map = new HashMap<>();
//            for(int i=1; i<=edges.length; i++){
//                map.put(i, new HashMap<>());
//            }
//            for(int i=0; i<edges.length; i++){
//                int v1 = edges[i][0];
//                int v2 = edges[i][1];
//
//                map.get(v1).put(v2, 1);
//                map.get(v2).put(v1, 1);
//            }
//
//            HashSet<Integer> visited = new HashSet<>();
//            LinkedList<Pair> que = new LinkedList<>();
//            Pair pp = new Pair();
//            pp.vtx = 1;
//            pp.acq = 1;
//            que.add(pp);
//
//            while (!que.isEmpty()){
//                Pair temp = que.remove();
////                System.out.println(temp.vtx);
//
//                if(visited.contains(temp.vtx)){
////                    int [] arr = new int[2];
////                    arr[0] = temp.acq;
////                    arr[1] = temp.vtx;
////                    return arr;
//                    System.out.println(temp.acq+"  "+temp.vtx);
//                    continue;
//                }
//
//                visited.add(temp.vtx);
//
//                for(int nbrs : map.get(temp.vtx).keySet()){
//                    if(!visited.contains(nbrs)){
//                        Pair new_p = new Pair();
//                        new_p.vtx = nbrs;
//                        new_p.acq = temp.vtx;
//                        que.add(new_p);
//                    }
//                }
//            }
//
//            return new int[2];
//        }
//
//        public class Pair{
//            int vtx;
//            int acq;
//        }
//    }
}
