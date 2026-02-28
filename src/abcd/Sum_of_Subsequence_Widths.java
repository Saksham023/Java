package abcd;

import javax.print.attribute.standard.ReferenceUriSchemesSupported;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;

public class Sum_of_Subsequence_Widths {
    class Solution {
        public int sumSubseqWidths(int[] nums) {
            int ans = 0;
            Arrays.sort(nums);
            for(int i=0; i<nums.length; i++){
                for(int j=i+1; j<nums.length; j++){
                    int width = nums[j] - nums[i];
                    int mul = func(i,j);
                    ans += (width*mul);
                }
            }
            return ans;
        }

//       public static long factorial(int n) {
//            long  factorial = 1;
//            for (int i = 2; i <= n; i++)
//                factorial = factorial * i;
//            return factorial;
//        }
//
//        public static  int nCr(int n, int r) {
//            long ans = factorial(n) / (factorial(r) * factorial(n - r));
//            int f = (int)ans;
//            System.out.println();
//            return f;
//        }

        static long printNcR(int n, int r)
        {
            long p = 1, k = 1;
            if (n - r < r) {
                r = n - r;
            }

            if (r != 0) {
                while (r > 0) {
                    p *= n;
                    k *= r;

                    long m = __gcd(p, k);
                    p /= m;
                    k /= m;

                    n--;
                    r--;
                }
            }
            else {
                p = 1;
            }
            return p;
        }

        static long __gcd(long n1, long n2)
        {
            long gcd = 1;

            for (int i = 1; i <= n1 && i <= n2; ++i) {
                if (n1 % i == 0 && n2 % i == 0) {
                    gcd = i;
                }
            }
            return gcd;
        }

        public static int func(int si, int ei){
            if(ei-si == 1){
                return 1;
            }
            int n = ei-si-1;
            long ans = 1;
            for(int r=1; r<=n; r++){
                ans += printNcR(n,r);
            }
            int a = (int)ans;
            return a;
        }
    }




    // TLE
//    class Solution {
//        public int sumSubseqWidths(int[] arr) {
//            Arrays.sort(arr);
//            func(arr,0,new ArrayList<>(), false);
//            return ans;
//        }
//
//        static int ans = 0;
//        public static void func(int [] arr, int si, ArrayList<Integer> list, boolean add){
//            if(list.size()>1 && add){
//                ans += list.get(list.size()-1)-list.get(0);
////                System.out.println(list);
//            }
//            if(si == arr.length){
//                return;
//            }
//
//            list.add(arr[si]);
//            func(arr, si+1, list, true);
//            list.remove(list.size()-1);
//            func(arr,si+1, list, false);
//        }
//    }
}


//[5,69,89,92,31,16,25,45,63,40,16,56,24,40,75,82,40,12,50,62,92,44,67,38,92,22,91,24,26,21,100,42,23,56,64,43,95,76,84,79,89,4,16,94,16,77,92,9,30,13]