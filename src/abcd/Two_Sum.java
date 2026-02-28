package abcd;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class Two_Sum {
    public static void main(String[] args) {
        System.out.println(func(new int[]{1, 12, 3, 2, 5,1,50}));;
    }

    public static int func(int [] arr){
        Arrays.sort(arr);
        int [] sum = new int[arr.length];

        int ans = 0;

        sum[0] = 0;
        for(int i=1; i<arr.length; i++){
            sum[i] = sum[i-1] + arr[i-1];
            if(sum[i] > arr[i]){
                ans = sum[i] + arr[i];
            }
        }
//        System.out.println(curr);

        return ans;
    }
}
