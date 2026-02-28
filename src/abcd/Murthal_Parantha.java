package abcd;

import java.util.Scanner;

public class Murthal_Parantha {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int para = sc.nextInt();
        int n = sc.nextInt();
        int [] cooks = new int[n];
        for(int i=0; i<cooks.length; i++){
            cooks[i] = sc.nextInt();
        }

        int lo = 0;
        int hi = cooks[0]*para*(para+1);
        int ans = Integer.MAX_VALUE;

        while (lo <= hi){
            int mid = (lo+hi)/2;

            if(isPossible(cooks, para, mid)){
                ans = mid;
                hi = mid-1;
            }
            else{
                lo = mid+1;
            }
        }

        System.out.println(ans);
    }

    public static boolean isPossible(int [] arr, int parantha, int time){
        int para_done = 0;
        for(int i=0; i<arr.length; i++){
            int rank = arr[i];
            int num = 0;
            int ti = 0;
            while (ti < time){
                num++;
                ti += num*rank;
            }
//            if(time==7){
//                System.out.println(num+" *");
//            }
            if(ti > time){
                para_done += (num-1);
            }
            else{
                para_done += num;
            }
            if(para_done >= parantha){
                return true;
            }
        }

        return false;
    }
}
