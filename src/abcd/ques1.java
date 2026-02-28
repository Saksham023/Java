package abcd;

import java.util.*;

public class ques1 {
    public static void main(String[] args) {
        int [] arr = {20,30,5,50,50};
//        int [] arr = {1,2,1};
        System.out.println(func(arr));
    }

    public static int func(int [] arr){
        int si = 0;
        int ei=0;
        int ans = -1;
        int sum = 0;

        while (ei<arr.length){
            sum += arr[ei];

            if(ei>si){
                if(arr[ei] <= arr[ei-1]){
                    si=ei;
                    sum = arr[si];
                }
            }

            if((ei-si+1)>1){
                ans = Math.max(ans, sum);
            }
            ei++;
        }

        return ans;
    }
}
