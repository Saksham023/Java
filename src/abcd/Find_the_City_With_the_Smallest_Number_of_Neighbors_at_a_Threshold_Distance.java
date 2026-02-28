package abcd;

import java.util.ArrayList;
import java.util.Arrays;

public class Find_the_City_With_the_Smallest_Number_of_Neighbors_at_a_Threshold_Distance {
    public static void main(String[] args) {

    }

    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        int [][] graph = new int[n][n];

        for(int [] a : graph){
            Arrays.fill(a, 100000000);
        }
        for(int i=0; i<n; i++){
            graph[i][i] = 0;
        }

        for(int i=0; i<edges.length; i++){
            int v1 = edges[i][0];
            int v2 = edges[i][1];
            int cost = edges[1][2];

            graph[v1][v2] = cost;
            graph[v2][v1] = cost;
        }

        for(int k=0; k<n; k++){
            for(int i=0; i<n; i++){
                for(int j=0; j<n; j++){
                    if(graph[i][j] > graph[i][k] + graph[k][j]){
                        graph[i][j] = graph[i][k] + graph[k][j];
                        graph[j][i] = graph[i][j];
                    }
                }
            }
        }

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                System.out.print(graph[i][j]+" ");
            }
            System.out.println();
        }

        int ans = -1;
        int min = Integer.MAX_VALUE;
        for(int i=0; i<n; i++){
            int count = 0;
            for(int j=0; j<n; j++){
                if(graph[i][j] <= distanceThreshold){
                    count++;
                }
            }
            System.out.println(count);
            if(count <= min){
                ans = i;
                min = count;
            }
        }

        return ans;
    }
}
