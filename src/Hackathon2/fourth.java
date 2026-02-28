package Hackathon2;

import java.util.*;
public class fourth {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i=0; i<t; i++){
            int y = sc.nextInt();
            int x = sc.nextInt();
            System.out.println(func(y,x));
        }
    }

    public static int func(int a,int b){
        boolean [] arr = new boolean[b +1];
        Arrays.fill(arr, true);
        arr[0] = false;
        arr[1] = false;
        for(int i = 2; i*i<= b; i++){
            if(arr[i]){
                for(int temp = 2; temp*i <= b; temp++){
                    arr[temp*i] = false;
                }
            }
        }
        int ans = 0;
        for(int i = a; i<(b +1); i++){
            if(arr[i]){
                ans++;
            }
        }

        return ans;
    }

}