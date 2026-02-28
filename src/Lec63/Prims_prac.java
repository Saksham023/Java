package Lec63;

import Lec41.P;

import java.util.HashMap;
import java.util.HashSet;
import java.util.PriorityQueue;

public class Prims_prac {

    HashMap<Integer, HashMap<Integer, Integer>> map;

    public Prims_prac(int v) {
        // TODO Auto-generated constructor stub
        this.map = new HashMap<>();
        for (int i = 1; i <= v; i++) {
            map.put(i, new HashMap<>());
        }
    }

    public void addEdge(int v1, int v2, int cost) {
        map.get(v1).put(v2, cost);
        map.get(v2).put(v1, cost);
    }

    public class Pair implements Comparable<Pair>{
        int vtx;
        int acq;
        int cost;

        public Pair(int vtx, int acq, int cost){
            this.vtx = vtx;
            this.acq = acq;
            this.cost = cost;
        }

        @Override
        public int compareTo(Pair o){
            return this.cost - o.cost;
        }

        @Override
        public String toString(){
            return this.vtx + " vai " + this.acq + " @ " + this.cost;
        }
    }

    public void func(){
        HashSet<Integer> visited = new HashSet<>();
        PriorityQueue<Pair> pq = new PriorityQueue<>();

        Pair pp = new Pair(1, 1, 0);
        pq.add(pp);

        while (!pq.isEmpty()){
            Pair temp = pq.remove();

            if(visited.contains(temp.vtx)){
                continue;
            }

            visited.add(temp.vtx);
            System.out.println(temp);

            for(int nbrs : map.get(temp.vtx).keySet()){
                if(!visited.contains(nbrs)){
                    Pair ppp = new Pair(nbrs, temp.vtx, map.get(temp.vtx).get(nbrs));
                    pq.add(ppp);
                }
            }
        }
    }







    public static void main(String[] args) {

    }
}
