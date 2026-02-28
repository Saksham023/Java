package abcd;

import Lec41.P;

import java.nio.channels.Pipe;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;

public class Shortest_Path_with_Alternating_Colors {
    public static void main(String[] args) {

    }

    public int[] shortestAlternatingPaths(int n, int[][] redEdges, int[][] blueEdges) {
        HashMap<Integer, HashMap<Integer, Integer>> redMap= new HashMap<>();
        HashMap<Integer, HashMap<Integer, Integer>> blueMap = new HashMap<>();

        for(int i=0; i<n; i++){
            redMap.put(i, new HashMap<>());
            blueMap.put(i, new HashMap<>());
        }

        for(int i=0; i<redEdges.length; i++){
            int v1 = redEdges[i][0];
            int v2 = redEdges[i][1];

            redMap.get(v1).put(v2, 1);
        }
        for(int i=0; i<blueEdges.length; i++){
            int v1 = blueEdges[i][0];
            int v2 = blueEdges[i][1];

            blueMap.get(v1).put(v2, 1);
        }

        int [] ans = new int[n];
        Arrays.fill(ans, Integer.MAX_VALUE);
        HashMap<Integer, Integer> visited = new HashMap<>();
        LinkedList<Pair> q = new LinkedList<>();

        Pair redp = new Pair(0, 0);
        Pair bluep = new Pair(0, 1);

        q.add(redp);
        q.add(bluep);

        int putt = 0;
        while (!q.isEmpty()){

            int size = q.size();
            for(int i=0; i<size; i++){
                Pair temp = q.remove();

                if(visited.containsKey(temp.vtx) && (visited.get(temp.vtx)== temp.color || visited.get(temp.vtx)== 2)){
                    continue;
                }

                ans[temp.vtx] = Math.min(ans[temp.vtx], putt);

                if(visited.containsKey(temp.vtx)){
                    visited.put(temp.vtx, 2);
                }
                else{
                    visited.put(temp.vtx, temp.color);
                }

                if(temp.color == 0){
                    for(int nbrs : blueMap.get(temp.vtx).keySet()){
                        Pair ppp = new Pair(nbrs, 1);
                        if(visited.containsKey(nbrs) && (visited.get(nbrs)==0)){
                            q.add(ppp);
                        }
                        else if(!visited.containsKey(nbrs)){
                            q.add(ppp);
                        }
                    }
                }
                else{
                    for(int nbrs : redMap.get(temp.vtx).keySet()){
                        Pair ppp = new Pair(nbrs, 0);
                        if(visited.containsKey(nbrs) && (visited.get(nbrs)==1)){
                            q.add(ppp);
                        }
                        else if(!visited.containsKey(nbrs)){
                            q.add(ppp);
                        }
                    }
                }
            }

            putt++;
        }

        for(int i=0; i<n; i++){
            if(ans[i] == Integer.MAX_VALUE){
                ans[i] = -1;
            }
        }

        return ans;
    }

    public class Pair{
        int vtx;
        int color;
        // 0 -> red
        // 1 -> blue
        public Pair(int vtx, int color){
            this.vtx = vtx;
            this.color = color;
        }
    }












//    public int[] shortestAlternatingPaths(int n, int[][] redEdges, int[][] blueEdges) {
//        HashMap<Integer, HashMap<Integer, Integer>> redMap = new HashMap<>();
//        HashMap<Integer, HashMap<Integer, Integer>> blueMap = new HashMap<>();
//
//        for(int i=0; i<n; i++){
//            redMap.put(i, new HashMap<>());
//            blueMap.put(i, new HashMap<>());
//        }
//
//        for(int i=0; i<redEdges.length; i++){
//            int v1 = redEdges[i][0];
//            int v2 = redEdges[i][1];
//
//            if(!redMap.containsKey(v1)){
//                redMap.put(v1, new HashMap<>());
//            }
//            redMap.get(v1).put(v2, 1);
//        }
//
//        for(int i=0; i<blueEdges.length; i++){
//            int v1 = blueEdges[i][0];
//            int v2 = blueEdges[i][1];
//
//            if(!blueMap.containsKey(v1)){
//                blueMap.put(v1, new HashMap<>());
//            }
//            blueMap.get(v1).put(v2, 1);
//        }
//
//        int [] ans = new int[n];
//        Arrays.fill(ans, -1);
//
//        for(int i=0; i<n; i++){
//            Pair pp = new Pair(0, 0);
//            char curr_color = 'b';
//
//            int pre_node = 0;
//
//            LinkedList<Pair> q = new LinkedList<>();
////            HashSet<Integer> visited = new HashSet<>();
//            q.add(pp);
//
//            while (!q.isEmpty()){
//                Pair temp = q.remove();
//
////                if(visited.contains(temp.vtx)){
////                    continue;
////                }
//
//                if(temp.vtx == i){
//                    ans[i] = temp.cost;
//                    break;
//                }
//
////                visited.add(temp.vtx);
//
//                if(curr_color == 'b'){
//                    for(int nbrs : redMap.get(temp.vtx).keySet()){
////                        if(!visited.contains(nbrs)){
//                        if(nbrs == pre_node){
//                            continue;
//                        }
//                            Pair ppp = new Pair(nbrs, temp.cost+1);
//                            q.add(ppp);
////                        }
//                    }
//                    curr_color = 'r';
//                }
//                else if(curr_color == 'r'){
//                    for(int nbrs : blueMap.get(temp.vtx).keySet()){
////                        if(!visited.contains(nbrs)){
//                        if(nbrs == pre_node){
//                            continue;
//                        }
//                            Pair ppp = new Pair(nbrs, temp.cost+1);
//                            q.add(ppp);
////                        }
//                    }
//                    curr_color = 'b';
//                }
//
//                pre_node = temp.vtx;
//            }
//
//
//            pp = new Pair(0, 0);
//            curr_color = 'r';
//
//            q = new LinkedList<>();
////            visited = new HashSet<>();
//            q.add(pp);
//
//            while (!q.isEmpty()){
//                Pair temp = q.remove();
//
////                if(visited.contains(temp.vtx)){
////                    continue;
////                }
//
//                if(temp.vtx == i){
//                    if(ans[i]==-1 || ans[i] > temp.cost){
//                        ans[i] = temp.cost;
//                        break;
//                    }
//                }
//
////                visited.add(temp.vtx);
//
//                if(curr_color == 'b'){
//                    for(int nbrs : redMap.get(temp.vtx).keySet()){
////                        if(!visited.contains(nbrs)){
//                        if(nbrs == pre_node){
//                            continue;
//                        }
//                            Pair ppp = new Pair(nbrs, temp.cost+1);
//                            q.add(ppp);
////                        }
//                    }
//                    curr_color = 'r';
//                }
//                else if(curr_color == 'r'){
//                    for(int nbrs : blueMap.get(temp.vtx).keySet()){
////                        if(!visited.contains(nbrs)){
//                        if(nbrs == pre_node){
//                            continue;
//                        }
//                            Pair ppp = new Pair(nbrs, temp.cost+1);
//                            q.add(ppp);
////                        }
//                    }
//                    curr_color = 'b';
//                }
//
//                pre_node = temp.vtx;
//            }
//        }
//
//        return ans;
//    }
//
//
//    public class Pair{
//        int vtx;
//        int cost;
//
//        Pair(int vtx, int cost){
//            this.vtx = vtx;
//            this.cost = cost;
//        }
//    }





















//    public int[] shortestAlternatingPaths(int n, int[][] redEdges, int[][] blueEdges) {
//
//        HashMap<Integer, HashMap<Integer, Character >> map = new HashMap<>();
//
//        for(int i=0; i<redEdges.length; i++){
//            int v1 = redEdges[i][0];
//            int v2 = redEdges[i][1];
//
//            if(!map.containsKey(v1)){
//                map.put(v1, new HashMap<>());
//            }
//            map.get(v1).put(v2, 'r');
//        }
//
//        for(int i=0; i<blueEdges.length; i++){
//            int v1 = blueEdges[i][0];
//            int v2 = blueEdges[i][1];
//
//            if(!map.containsKey(v1)){
//                map.put(v1, new HashMap<>());
//            }
//            map.get(v1).put(v2, 'b');
//        }
//        int [] ans = new int[n];
//        Arrays.fill(ans, -1);
//
//        for(int i=0; i<n; i++){
//            Pair pp = new Pair(0, 0, 'x', "0");
//            HashSet<Integer> visited = new HashSet<>();
//            LinkedList<Pair> q = new LinkedList<>();
//            q.add(pp);
//
//            while (!q.isEmpty()){
//                Pair temp = q.remove();
////                System.out.println(i+"    "+temp.vtx);
//
//                if(visited.contains(temp.vtx)){
//                    continue;
//                }
//
//                if(temp.vtx == i){
//                    ans[i] = temp.cost;
////                    System.out.println(temp.path);
//                    break;
//                }
//
//                visited.add(temp.vtx);
//
//                if(map.get(temp.vtx) != null) {
//                    for (int nbrs : map.get(temp.vtx).keySet()) {
//                        if(!visited.contains(nbrs)) {
//                            if (temp.color != 'b') {
//                                if (map.get(temp.vtx).get(nbrs) == 'b') {
//                                    Pair ppp = new Pair(nbrs, temp.cost + 1, 'b', temp.path + nbrs + 'b');
//                                    q.add(ppp);
//                                }
//                            }
//                            if (temp.color != 'r') {
//                                if (map.get(temp.vtx).get(nbrs) == 'r') {
//                                    Pair ppp = new Pair(nbrs, temp.cost + 1, 'r', temp.path + nbrs + 'r');
//                                    q.add(ppp);
//                                }
//                            }
//                        }
//                    }
//                }
//            }
//        }
//
//        return ans;
//
//    }
//
//    public class Pair{
//        int vtx;
//        int cost;
//        char color;
//        String path;
//
//        public Pair(int vtx, int cost, char color, String path){
//            this.vtx = vtx;
//            this.cost = cost;
//            this.color = color;
//            this.path = path;
//        }
//    }
}
