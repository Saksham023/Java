package CodeForces10Jun;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class secong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        while (t-- > 0){
            int n = sc.nextInt();
            int [] arr = new int[n];
            ArrayList<Integer> list = new ArrayList<>();
            for(int i=0; i<n; i++){
                arr[i] = sc.nextInt();
                list.add(arr[i]);
            }
            if(n==1){
                System.out.println(-1);
                continue;
            }
            Collections.sort(list);
//            System.out.println(list);
            ArrayList<Integer> ans = new ArrayList<>();
            if(func(arr, ans, list, 0)){
                for(int i=0; i<ans.size(); i++){
                    System.out.print(ans.get(i)+" ");
                }
                System.out.println();
            }
            else{
                System.out.println(-1);
            }

        }
    }

    public static boolean func(int[] arr, ArrayList<Integer> ans, ArrayList<Integer> list, int idx) {
        if (list.size() == 0) {
            return true;
        }
        if(idx >= arr.length){
            return false;
        }

        int ii = -1;
        for (int i = 0; i < list.size(); i++) {
            if (arr[idx] == list.get(i)) {
                continue;
            }
            int temp = list.get(i);
            ans.add(temp);
            list.remove((Integer) temp);
            ii = i;
            if (func(arr, ans, list, idx + 1)) {
                return true;
            }
            ans.remove((Integer) temp);
            list.add(i, temp);
        }

        return false;
    }
}
