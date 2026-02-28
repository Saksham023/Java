package CodeforcesContest8Mar;

import java.util.*;

public class three {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            HashMap<Integer, Integer> map = new HashMap<>();
            int n = sc.nextInt();
            int m = sc.nextInt();

            int [][] arr = new int[m][2];
            int wt = 0;
            for(int i=0; i<m; i++){
                arr[i][0] = sc.nextInt();
                arr[i][1] = sc.nextInt();
                map.put(arr[i][0], i+1);
//                wt += arr[i][1];
            }

            Arrays.sort(arr, new Comparator<int[]>() {
                @Override
                public int compare(int[] o1, int[] o2) {
                    if(o1[1] > o2[1]){
                        return 1;
                    }
                    else{
                        return -1;
                    }
                }
            });

            ArrayList<Integer> list = new ArrayList<>();

            for(int i=0; i<(2*n); i++){
                wt += arr[i][1];
                list.add(arr[i][0]);
            }

            Collections.sort(list);
            System.out.println(wt);

            for(int i=0; i<n; i++){
                int a1 = list.get(i);
                int a2 = list.get(list.size()-i-1);
                System.out.println(map.get(a1) + " " + map.get(a2));
            }
            System.out.println();
        }
    }
}
