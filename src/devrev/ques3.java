package devrev;

import java.util.Arrays;

public class ques3 {
    public static void main(String[] args) {
        int [] arr = {1,1,1,1};
        System.out.println(func("aaaaaa", arr));
    }

    public static String func(String s, int [] roll){
        int [] arr = new int[s.length()];
        Arrays.sort(roll);
        for(int i=0; i<arr.length; i++){
            int idx = bs(roll, i+1);
            int num = roll.length - idx;
            arr[i] = num;
        }

        for(int n : arr){
            System.out.print(n+" ");
        }
        System.out.println();
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            int n = ch-'a';
            n += arr[i];
            n = n%26;

            char c = (char)('a' + n);
            sb.append(c);
        }

        return sb.toString();
    }

    public static int bs(int [] arr, int num){
        int lo = 0;
        int hi = arr.length-1;

        while (lo <= hi){
            int mid = (lo+hi)/2;

            if(arr[mid] == num){
                while (mid>=0 && arr[mid]==num){
                    mid--;
                }
                return mid+1;
            }
            else if(arr[mid] > num){
                hi = mid-1;
            }
            else{
                lo = mid+1;
            }
        }

        return lo;
    }
}
