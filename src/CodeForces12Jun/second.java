//package CodeForces12Jun;
//
//import java.util.Arrays;
//import java.util.Collections;
//import java.util.Scanner;
//
//public class second {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//            int n = sc.nextInt();
//            int t = sc.nextInt();
//
//            int [] arr = new int[n];
//
//            Integer [] arr1 = new Integer[];
//        for(int i=0; i<n; i++){
//                arr[i] = sc.nextInt();
//                arr1[i] = arr[i];
//            }
//
//
//            Arrays.sort(arr1, Collections.reverseOrder());
//            arr = func(arr);
//            long [] sum = new long[n];
//            long temp = 0;
//            for(int i=0; i<n; i++){
//                temp += arr[i];
//                sum[i] = temp;
//            }
//
//            while (t-- > 0){
//                int x = sc.nextInt();
//                int y = sc.nextInt();
//
//                int leave = x-y;
//
//                long ans = 0;
//
//                if(leave==0){
//                    ans = sum[x-1];
//                }
//                else{
//                    ans = sum[x-1] - sum[leave-1];
//                }
//
//                System.out.println(ans);
//            }
//    }
//
//
//    public static long[] func(long [] arr){
//        long [] temp = new long[arr.length];
//        int idx = 0;
//        for(int i=(arr.length-1); i>=0; i--){
//            temp[idx] = arr[i];
//            idx++;
//        }
//        return temp;
//    }
//}
