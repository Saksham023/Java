package abcd;

import java.util.*;

public class Find_Eventual_Safe_States {
    public static void main(String[] args) {

    }

    public List<Integer> eventualSafeNodes(int[][] graph) {
        HashMap<Integer, HashMap<Integer, Integer>> map = new HashMap<>();
        HashMap<Integer, HashMap<Integer, Integer>> rev_map = new HashMap<>();

        boolean [] safe = new boolean[graph.length];

        for(int i=0; i<graph.length; i++){
            map.put(i, new HashMap<>());
            rev_map.put(i, new HashMap<>());
        }

        LinkedList<Integer> q = new LinkedList<>();

        for(int i=0; i<graph.length; i++){
            if(graph[i].length == 0){
                q.add(i);
            }

            for(int j=0; j<graph[i].length; j++){
                map.get(i).put(graph[i][j], 1);
                rev_map.get(graph[i][j]).put(i, 1);
            }
        }

        System.out.println(map);
        System.out.println(rev_map);

        while (!q.isEmpty()){
            int temp = q.remove();
            safe[temp] = true;

            for(int par : rev_map.get(temp).keySet()){
                map.get(par).remove(temp);
                if(map.get(par).size() == 0){
                    q.add(par);
                }
            }
        }

        List<Integer> ans = new ArrayList<>();
        for(int i=0; i< safe.length; i++){
            if(safe[i]){
                ans.add(i);
            }
        }

        return ans;
    }












//    public List<Integer> eventualSafeNodes(int[][] graph) {
//        List<Integer> ter  = new ArrayList<>();
//        for(int i=0; i<graph.length; i++){
//            if(graph[i].length == 0){
//                ter.add(i);
//            }
//        }
//
//        List<Integer> ans = new ArrayList<>(ter);
//
//        for(int x=0; x<graph.length; x++){
//            for(int i=0; i<graph.length; i++){
//                if(ter.contains(i)){
//                    continue;
//                }
//                boolean add = true;
//                for(int j=0; j<graph[i].length; j++){
//                    if(!ter.contains(graph[i][j])){
//                        add = false;
//                        break;
//                    }
//                }
//                if(add){
//                    ans.add(i);
//                }
//            }
//            if(ter.equals(ans)){
//                break;
//            }
//            ter.clear();
//            ter.addAll(ans);
//        }
//        Collections.sort(ans);
//        return ans;
//    }
}
