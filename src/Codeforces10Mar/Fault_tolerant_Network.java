package Codeforces10Mar;

import java.util.Scanner;

public class Fault_tolerant_Network {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            int [] arr1 = new int[n];
            int [] arr2 = new int[n];

            for(int i=0; i<n; i++){
                arr1[i] = sc.nextInt();
            }
            int n1 = arr1[0];
            int n2 = arr1[n-1];
            int min_idx_start_in2 = 0;
            int min_idx_end_in2 = 0;
            int m1 = Integer.MAX_VALUE;
            int m2 = Integer.MAX_VALUE;
            for(int i=0; i<n; i++){
                arr2[i] = sc.nextInt();
//                if(i!=0 && i!=(n-1)){
                    int temp = Math.abs(arr2[i] - n1);
                    if(temp < m1){
                        m1 = temp;
                        min_idx_start_in2 = i;
                    }
                    temp = Math.abs(arr2[i] - n2);
                    if(temp < m2){
                        m2 = temp;
                        min_idx_end_in2 = i;
                    }
//                }
            }
            n1 = arr2[0];
            n2 = arr2[n-1];
            int min_idx_start_in1 = 0;
            int min_idx_end_in1 = 0;
            m1 = Integer.MAX_VALUE;
            m2 = Integer.MAX_VALUE;
            for(int i=0; i<n; i++){
//                if(i!=0 && i!=(n-1)) {
                    int temp = Math.abs(arr1[i] - n1);
                    if (temp < m1) {
                        m1 = temp;
                        min_idx_start_in1 = i;
                    }
                    temp = Math.abs(arr1[i] - n2);
                    if (temp < m2) {
                        m2 = temp;
                        min_idx_end_in1 = i;
                    }
//                }
            }
//            System.out.println(min_idx_end_in1);
//            System.out.println(min_idx_end_in2);
//            System.out.println(min_idx_start_in1);
//            System.out.println(min_idx_start_in2);
            long temp = Math.abs(arr1[0]-arr2[0]);
            long temp1 = Math.abs(arr1[n-1]-arr2[n-1]);
            long ans1 = temp+temp1;
//            System.out.println(ans1);

            long temp2 = Math.abs(arr1[n-1] - arr2[min_idx_end_in2]);
            long temp3 = Math.abs(arr2[n-1] - arr1[min_idx_end_in1]);
            long ans2 = temp + temp2 + temp3;
//            System.out.println(ans2);

            long temp4 = Math.abs(arr1[0] - arr2[min_idx_start_in2]);
            long temp5 = Math.abs(arr2[0] - arr1[min_idx_start_in1]);
            long ans3 = temp4 + temp5 + temp1;
//            System.out.println(ans3);

            long ans4 = temp2+temp3+temp4+temp5;

            long temp6 = Math.abs(arr1[0]-arr2[n-1]);
            long temp7 = Math.abs(arr1[n-1]-arr2[0]);
            long ans5 = temp6+temp7;
//            System.out.println(ans4);

            System.out.println(Math.min(Math.min(ans1, ans2), Math.min(Math.min(ans3, ans4), ans5)));
        }
    }
}
