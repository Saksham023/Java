package abcd;

import java.util.Arrays;
import java.util.HashMap;

public class Sum_of_Distances_in_Tree {
    public static void main(String[] args) {

    }

    class Solution {
        public int[] sumOfDistancesInTree(int n, int[][] edges) {
            int [][] graph = new int[n][n];
            for(int[] a : graph){
                Arrays.fill(a, 100000000);
            }
            for(int i=0; i<n; i++){
                graph[i][i] = 0;
            }

            for(int[] edge : edges){
                int v1 = edge[0];
                int v2 = edge[1];

                graph[v1][v2] = 1;
                graph[v2][v1] = 1;
            }

            for(int k=0; k<n; k++){
                for(int i=0; i<n; i++){
                    for(int j=0; j<n; j++){
                        graph[i][j] = Math.min(graph[i][j], (graph[i][k] + graph[k][j]));
                    }
                }
            }

            int [] arr = new int[n];

            for(int i=0; i<n; i++){
                int temp = 0;
                for(int j=0; j<n; j++){
//                    System.out.print(graph[i][j]+"  ");
                    if(i!=j){
                        temp += graph[i][j];
                    }
                }
                arr[i] = temp;
            }

            return arr;
        }
    }
}
