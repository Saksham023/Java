package abcd;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Valid_Triangle_Number {
    public static void main(String[] args) {
        int arr [] = {2,2,3,4};
        System.out.println(triangleNumber(arr));
    }

    public static int triangleNumber(int[] nums) {
        if(nums.length < 3){
            return 0;
        }
        Arrays.sort(nums);
        int ans = 0;
        for(int i=2; i<nums.length; i++){
            int l = 0;
            int h = i-1;
            while(l < h){
                if(nums[l] + nums[h] > nums[i]){
                    ans += (h - l);
                    h--;
                }
                else{
                    l++;
                }
            }
        }
        return ans;
    }






    //TLE
//    public static int triangleNumber(int[] nums) {
//        Arrays.sort(nums);
//        return func(nums, new ArrayList<>(), 0);
//    }
//
//    public static int func(int [] arr, List<Integer> list, int idx){
//        if(list.size() == 3){
//            if(isTriangle(list)){
////                System.out.println(list);
//                return 1;
//            }
//            return 0;
//        }
//        int a = 0;
//        for(int i=idx; i<(arr.length - 2 + list.size()); i++){
//            list.add(arr[i]);
//            a += func(arr, list, i+1);
//            list.remove(list.size()-1);
//        }
//        return a;
//    }
//
//    public static boolean isTriangle(List<Integer> list){
//        if(list.get(0) + list.get(1) <= list.get(2)){
//            return false;
//        }
//
//        if(list.get(2) - list.get(0) >= list.get(1)){
//            return false;
//        }
//
//        return true;
//    }
}
