package abcd;

import java.util.*;

public class Evaluate_Division {
    public static void main(String[] args) {

    }

    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        HashMap<String, HashMap<String , Double>> map = new HashMap<>();

        for(int i=0; i<equations.size(); i++){
            String s1 = equations.get(i).get(0);
            String s2 = equations.get(i).get(1);
            if(!map.containsKey(s1)){
                map.put(s1, new HashMap<>());
            }
            if(!map.containsKey(s2)){
                map.put(s2, new HashMap<>());
            }
            map.get(s1).put(s2, values[i]);
            map.get(s2).put(s1, 1/values[i]);
        }

        double[] arr = new double[queries.size()];
        for(int i=0; i<queries.size(); i++){
            String s1 = queries.get(i).get(0);
            String s2 = queries.get(i).get(1);
            if(!map.containsKey(s2)){
                arr[i] = -1;
            }
            if(!map.containsKey(s1)){
                arr[i] = -1;
            }
            else if(map.get(s1).containsKey(s2)){
                arr[i] = map.get(s1).get(s2);
            }
            else{
                arr[i] = func(queries.get(i).get(0), queries.get(i).get(1), map);
            }
        }
        return arr;

    }

    public double func(String s1, String s2, HashMap<String, HashMap<String , Double>> map){
        HashSet<String> visited = new HashSet<>();
        LinkedList<pair> q = new LinkedList<>();
        pair temp = new pair(s1, 1);
        q.add(temp);
        while(!q.isEmpty()){
            pair tem = q.remove();

            if(visited.contains(tem.str)){
                continue;
            }

            if(tem.str.equals(s2)){
                return tem.val;
            }

            visited.add(tem.str);
            for(String nbrs : map.get(tem.str).keySet()){
                if(!visited.contains(nbrs)){
                    q.add(new pair(nbrs, tem.val * map.get(tem.str).get(nbrs)));
                }
            }
        }
        return (double)(-1);
    }

    public static class pair{
        String str;
        double val;
        pair(String s, double d){
            str = s;
            val = d;
        }
    }
}
