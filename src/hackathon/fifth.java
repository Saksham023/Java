package hackathon;

import java.util.Arrays;
import java.util.Scanner;

public class fifth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        func(n);
    }

    public static void func(int x){
        int n = 10000000;
        boolean [] arr = new boolean[n+1];
        Arrays.fill(arr, true);
        arr[0] = false;
        arr[1] = false;
        for(int i=2; i*i<=n; i++){
            if(arr[i]){
                for(int mul = 2; mul*i <= n; mul++){
                    arr[mul*i] = false;
                }
            }
        }
        int a = 0;
        for(int i=2; i<(n+1); i++){
            if(arr[i]){
                a++;
            }
            if(a==x){
                System.out.println(i);
                return;
            }
        }
    }
}
