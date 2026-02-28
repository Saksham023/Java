package abcd;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Find_K_Closest_Elements {
    public static void main(String[] args) {

    }

    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int i = 0;
        int j = arr.length - 1;
        while (j - i >= k) {
            if (Math.abs(arr[i] - x) > Math.abs(arr[j] - x)) {
                i++;
            } else {
                j--;
            }
        }
        List<Integer> result = new ArrayList<>(k);
        for (int p = i; p <= j; p++) {
            result.add(arr[p]);
        }
        return result;
    }





//    public List<Integer> findClosestElements(int[] arr, int k, int x) {
//        ArrayList<Integer> list = new ArrayList<>();
//        List<Integer> ans = new ArrayList<>();
//        for(int n : arr){
//            list.add(n);
//        }
//
//        while(k-- > 0){
//            int lo = 0;
//            int hi = list.size()-1;
//            boolean added = false;
//            while(lo<=hi){
//                int mid = hi+(lo-hi)/2;
//
//                if(list.get(mid) == x){
//                    ans.add(list.get(mid));
//                    list.remove(mid);
//                    added = true;
//                    break;
//                }
//
//                else if(list.get(mid) > x){
//                    hi = mid-1;
//                }
//
//                else{
//                    lo = mid+1;
//                }
//            }
//            if(!added){
//                if(hi<0){
//                    ans.add(list.get(lo));
//                    list.remove(lo);
//                    continue;
//                }
//                if(lo>=list.size()){
//                    ans.add(list.get(hi));
//                    list.remove(hi);
//                    continue;
//                }
//                if((list.get(lo) - x) < (x-list.get(hi))){
//                    ans.add(list.get(lo));
//                    list.remove(lo);
//                }
//                else{
//                    ans.add(list.get(hi));
//                    list.remove(hi);
//                }
//            }
//        }
//        Collections.sort(ans);
//        return ans;
//    }
}
