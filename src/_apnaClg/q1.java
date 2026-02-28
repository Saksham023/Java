package _apnaClg;

import Lec41.P;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;

public class q1 {
    public static void main(String[] args) {

    }

    public int func(int n, int [] arr, int [][] edges){
        HashMap<Integer, HashMap<Integer, Integer>> map = new HashMap<>();
        for(int i=1; i<=n; i++){
            map.put(i, new HashMap<>());
        }
        for(int [] edge : edges){
            int v1 = edge[0];
            int v2 = edge[1];

            map.get(v1).put(v2, 1);
            map.get(v2).put(v1, 1);
        }

        HashSet<Integer> visited = new HashSet<>();
        LinkedList<Pair> q = new LinkedList<>();
        Pair p = new Pair();
        p.vtx  = 1;
        p.str = ""+ arr[0];
        q.add(p);

        int ans = 0;

        while (!q.isEmpty()){
            Pair temp = q.remove();

            if(visited.contains(temp.vtx)){
                continue;
            }

            visited.add(temp.vtx);

            if(isGood(temp.str)){
                ans++;
            }

            for(int nbrs : map.get(temp.vtx).keySet()){
                if(!visited.contains(nbrs)){
                    Pair np = new Pair();
                    np.vtx = nbrs;
                    np.str = temp.str + arr[nbrs-1];
                    q.add(np);
                }
            }
        }

        return ans;
    }

    public boolean isGood(String str){
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }

        for(char ch : map.keySet()){
            int freq = map.get(ch);
            if(str.length()%2==0){
                if(freq >= str.length()/2){
                    return true;
                }
            }
            else{
                if(freq > str.length()/2){
                    return true;
                }
            }
        }
        return false;
    }

    public class Pair{
        int vtx;
        String str;
    }
}