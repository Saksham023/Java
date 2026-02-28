package abcd;

import java.util.Collections;
import java.util.Comparator;
import java.util.PriorityQueue;

public class K_Closest_Points_to_Origin {
    public static void main(String[] args) {

    }

    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Pair> heap = new PriorityQueue<>(new Comparator<Pair>() {
            @Override
            public int compare(Pair o1, Pair o2) {
                return (int) (o1.dis - o2.dis);
            }
        });

        for(int i=0; i<points.length; i++){
            int x = points[i][0];
            int y = points[i][1];
            long dis = (x*x)+(y*y);
            System.out.println(dis);

            Pair temp = new Pair();
            temp.x = x;
            temp.y = y;
            temp.dis = dis;

            heap.add(temp);
        }

        int [][] arr = new int[k][2];
        for(int i=0; i<k; i++){
            Pair temp = heap.remove();
            arr[i][0] = temp.x;
            arr[i][1] = temp.y;
        }

        return arr;
    }

    public class Pair{
        int x;
        int y;
        long dis;
    }
}
