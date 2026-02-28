package abcd;

import java.util.*;

public class Network_Delay_Time {
    public static void main(String[] args) {

    }

    public int networkDelayTime(int[][] times, int n, int k) {
        HashMap<Integer, HashMap<Integer, Integer>> map = new HashMap<>();

        for(int i=1; i<=n; i++){
            map.put(i, new HashMap<>());
        }

        for(int i=0; i<times.length; i++){
            int par = times[i][0];
            int child = times[i][1];
            int wt = times[i][2];

            map.get(par).put(child, wt);
        }

        HashSet<Integer> visited = new HashSet<>();
        PriorityQueue<Pair> q = new PriorityQueue<>(new Comparator<Pair>() {
            @Override
            public int compare(Pair o1, Pair o2) {
                return o1.cost - o2.cost;
            }
        });

        Pair pp = new Pair(k, 0);
        q.add(pp);

        int ans = -1;

        while (!q.isEmpty()){
            Pair temp = q.remove();

            if(visited.contains(temp.vtx)){
                continue;
            }

            visited.add(temp.vtx);

            ans = Math.max(ans, temp.cost);

            for (int nbrs : map.get(temp.vtx).keySet()){
                if(!visited.contains(nbrs)){
                    Pair ppp = new Pair(nbrs, temp.cost+map.get(temp.vtx).get(nbrs));
                    q.add(ppp);
                }
            }
        }

        for(int i=1; i<=n; i++){
            if(!visited.contains(i)){
                return -1;
            }
        }

        return ans;
    }

    public class Pair{
        int vtx;
        int cost;

        public Pair(int vtx, int cost){
            this.vtx = vtx;
            this.cost = cost;
        }
    }
}
