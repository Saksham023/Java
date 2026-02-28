package CodeforcesContest7Jun;

import java.util.*;

public class fifth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0){
            int n = sc.nextInt();
            int k = sc.nextInt();
            long ans = 0;
            int [] arr = new int[n];

            for(int i=0; i<n; i++){
                arr[i] = sc.nextInt();
            }

            int [] rem = new int[n];

            for(int i=0; i<n; i++){
                ans += arr[i]/k;
                rem[i] = arr[i]%k;
            }

            Arrays.sort(rem);

            int si = 0;
            int ei = n-1;

            while (si < ei){
                if(rem[si] + rem[ei] >= k){
                    ans++;
                    si++;
                    ei--;
                }
                else{
                    si++;
                }
            }

            System.out.println(ans);

        }
    }
}
