package CodeforcesContest8Mar;

import java.util.Scanner;

public class Rescheduling_the_Exam {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            int d = sc.nextInt();

            int [] arr = new int[n];

            for(int i=0; i<n; i++){
                arr[i] = sc.nextInt();;
            }

//            int mini = arr[func(arr)];
            int idx = func(arr);
            int ans = Integer.MIN_VALUE;


        }
    }

    public static int func(int [] arr){
        int min = Integer.MAX_VALUE;
        int ans = -1;
        for(int i=1; i<arr.length; i++){
            int temp = arr[i] - arr[i-1];
            if(temp < min){
                min = temp;
                ans = i;
            }
        }
        return ans;
    }
}
