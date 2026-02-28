package abcd;

import java.util.*;

public class Course_Schedule_IV {
    public static void main(String[] args) {

    }

    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        boolean [][] graph = new boolean[numCourses][numCourses];
        for(int i=0; i<numCourses; i++){
            graph[i][i] = true;
        }

        for(int i=0; i<prerequisites.length; i++){
            int x = prerequisites[i][0];
            int y = prerequisites[i][1];

            graph[x][y] = true;
        }

        for(int k=0; k<numCourses; k++){
            for(int i=0; i<numCourses; i++){
                for(int j=0; j<numCourses; j++){
                    if(!graph[i][j]){
                        graph[i][j] = graph[i][k] && graph[k][j];
                    }
                }
            }
        }

        List<Boolean> ans = new ArrayList<>();
        for(int i=0; i<queries.length; i++){
            int x = queries[i][0];
            int y = queries[i][1];

            ans.add(graph[x][y]);
        }

        return ans;
    }









//    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
//        HashMap<Integer, HashSet<Integer>> map = new HashMap<>();
//
//        for(int i=0; i<numCourses; i++){
//            map.put(i, new HashSet<>());
//        }
//
//        for(int i=0; i<prerequisites.length; i++){
//            int v1 = prerequisites[i][0];
//            int v2 = prerequisites[i][1];
//
//            map.get(v1).add(v2);
//        }
//
//        List<Boolean> ans = new ArrayList<>();
//
//        for(int i=0; i<queries.length; i++){
//            int v1 = queries[i][0];
//            int v2 = queries[i][1];
//
//            boolean temp = false;
//            LinkedList<Integer> q = new LinkedList<>();
//            HashSet<Integer> visited = new HashSet<>();
//            q.add(v1);
//
//            while (!q.isEmpty()){
//                int rem = q.remove();
//
//                if(visited.contains(rem)){
//                    continue;
//                }
//
//                visited.add(rem);
//
//                if(rem == v2){
//                    temp = true;
//                    break;
//                }
//
//                for(int nbrs : map.get(rem)){
//                    if(!visited.contains(nbrs)){
//                        q.add(nbrs);
//                    }
//                }
//            }
//
//            ans.add(temp);
//        }
//
//        return ans;
//    }
}
