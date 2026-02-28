package hackathon_acc;

import java.io.*;
import java.util.*;


public class second {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter wr = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine().trim());
        for(int t_i = 0; t_i < T; t_i++)
        {
            int N = Integer.parseInt(br.readLine().trim());
            int M = Integer.parseInt(br.readLine().trim());
            String[] arr_A = br.readLine().split(" ");
            long[] A = new long[N];
            for(int i_A = 0; i_A < arr_A.length; i_A++)
            {
                A[i_A] = Long.parseLong(arr_A[i_A]);
            }

            int out_ = Possibility(N, M, A);
            System.out.println(out_);

        }

        wr.close();
        br.close();
    }
    static int Possibility(int n , int m, long[] arr){
        // Write your code here

        for(int i = 0 ;i<m; i++){
            for(int j = 0 ; j<arr.length-2; j++){
                if(arr[j]>arr[j+1]){
                    arr = change(arr,j+1);
                    break;
                }
            }
        }
        if(Increasing(arr)){
            return 1;
        }
        else{
            return 0;
        }




    }
    public static boolean Increasing(long [] arr){
        for(int i =0 ;i<arr.length; i++){
            if(arr[i]>arr[i+1]){
                return false;
            }
        }
        return true;
    }
    private static long[] change(long []arr, int i){
        int sum = 0;
        for(int j = i; j<i+3; j++){
            sum += arr[j];
        }
        arr[i] = sum;

        long []brr = new long[arr.length-2];

        for(int j = 0; j<brr.length; j++){
            if(j<=i){
                brr[j] = arr[j];
            }
            else{
                brr[j] = arr[j+2];
            }
        }
        brr[i] = sum;
        return brr;
    }


}