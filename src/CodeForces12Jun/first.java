package CodeForces12Jun;

import java.util.Scanner;

public class first {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0){
            int n = sc.nextInt();
            int ener = sc.nextInt();

            int [] arr = new int[n];

            int sum = 0;
            for(int i=0; i<n; i++){
                arr[i] = sc.nextInt();
                sum += arr[i];
            }
            if((sum-ener) <= 0){
                System.out.println('0');
            }else{
                System.out.println(sum - ener);
            }


        }
    }


}
