package abcd;

import java.util.*;

public class Two_City_Scheduling {
    public static void main(String[] args) {
        int [][] arr = {{10,20},{30,200},{400,50},{30,20}};
        System.out.println(twoCitySchedCost(arr));
    }

    public static int twoCitySchedCost(int[][] costs) {
        ArrayList<int []> list = new ArrayList<>();

        for(int i=0; i<costs.length; i++){
            int temp = Math.abs(costs[i][0] - costs[i][1]);
            list.add(new int[]{temp, i});
        }

        Collections.sort(list, new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                if(o1[0] < o2[0]){
                    return 1;
                }
                else{
                    return -1;
                }
            }
        });
        int a=0, b=0;
        int ans = 0;
        while(a<costs.length/2 && b<costs.length/2){
            int idx = list.get(0)[1];
            list.remove(0);
            if(costs[idx][0] < costs[idx][1]){
                a++;
                System.out.println(costs[idx][0]);
                ans += costs[idx][0];
            }
            else{
                b++;
                System.out.println(costs[idx][1]);
                ans += costs[idx][1];
            }
        }

        while(a<costs.length/2){
            int idx = list.get(0)[1];
            list.remove(0);
            a++;
            System.out.println(costs[idx][0]);
            ans += costs[idx][0];
        }

        while(b<costs.length/2){
            int idx = list.get(0)[1];
            list.remove(0);
            b++;
            System.out.println(costs[idx][1]);
            ans += costs[idx][1];
        }

        return ans;
    }
}
