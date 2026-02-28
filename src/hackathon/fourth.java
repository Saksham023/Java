package hackathon;

import java.util.Scanner;

public class fourth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int [] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(func(arr,k));
    }

    public static int func(int[] arr, int k) {
        if (k == 0) {
            return k;
        }
        int si = 0;
        int ei = 0;
        int p = 1;
        int ans = 0;
        while (ei < arr.length) {
            p *= arr[ei];
            while (p >= k && si <=ei) {
                p /= arr[si];
                si++;
            }
            ans += (ei - si + 1);
            ei++;
        }
        return ans;
    }
}
