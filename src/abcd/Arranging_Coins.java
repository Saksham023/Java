package abcd;

import java.util.ArrayList;

public class Arranging_Coins {
    public static void main(String[] args) {

    }

    public int arrangeCoins(int n) {
        long lo = 1;
        long hi = n;
        long ans = 0;
        while(lo<=hi){
            long mid = (lo+hi)/2;

            long total = (mid*(mid+1))/2;
            if(total == n){
                return (int) mid;
            }

            else if(total > n){
                ans = (mid-1);
                hi = mid-1;
            }

            else{
                lo = mid+1;
            }
        }
        return (int) ans;
    }



    // TLE
//    public int arrangeCoins(int n) {
//        if (n == 1) {
//            return 1;
//        }
//        int count = 2;
////        int [] arr = new int[n];
//        ArrayList<Integer> arr = new ArrayList<>();
//        arr.add(1);
//        while (true) {
//            int temp = arr.get(arr.size() - 1) + count;
//            arr.add(temp);
//            count++;
//            if (temp == n) {
//                return arr.size();
//            } else if (temp > n) {
//                return arr.size() - 1;
//            }
//        }
//    }
}
