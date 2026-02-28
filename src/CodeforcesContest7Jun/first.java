package CodeforcesContest7Jun;

import java.util.Scanner;

public class first {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while (n-- > 0){
            int num = sc.nextInt();
            int diff = 1;
            while (diff <= (num - 2)) {
                int mid = func(num, diff);
                if(mid != -1){
                    int left = mid-diff;
                    int right = num - mid - left;
                    System.out.println(left + " " + mid + " " + right);
                    break;
                }
                diff++;
            }
        }
    }

    public static int func(int n, int diff){
        int lo = 3;
        int hi = n - 3;
        int fir=-1;
        while (lo <= hi){
            int mid = lo + (hi-lo)/2;

            if(ispossible(n, mid, diff)){
                fir = mid;
                hi = mid-1;
            }
            else{
                lo = mid+1;
            }
        }

        return fir;
    }
//
//    public class grp{
//        int first;
//        int sec;
//        int third;
//    }
//
//    public class g1{
//        boolean ispossi;
//        int sec;
//    }

    public static boolean ispossible(int total, int first, int diff){
        int sec = first - diff;
        int third = total - first - sec;

//        System.out.println(first+" "+sec+" "+third);
        if(third > 0 && third<sec){
            return true;
        }
        return false;
    }
}
