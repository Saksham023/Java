package CodeforcesContest7Jun;

import java.util.Scanner;

public class third {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();

        while (x-- > 0){
            int n = sc.nextInt();

            int [] arrival = new int[n];
            int [] completion = new int[n];

            for(int i=0; i<n; i++){
                arrival[i] = sc.nextInt();
            }
            for(int i=0; i<n; i++){
                completion[i] = sc.nextInt();
            }

            int [] ans = new int[n];
            int pre = completion[0];
            ans[0] = completion[0] - arrival[0];
            for(int i=1; i<n; i++){
                int temp = arrival[i];
                if(pre > temp){
                    temp = pre;
                }
                ans[i] = completion[i] - temp;
                pre = completion[i];
            }

            for (int i=0; i<n; i++){
                System.out.print(ans[i] + " ");
            }
            System.out.println();
        }
    }
}
