package CodeforcesContest7Jun;

import java.util.Scanner;

public class second {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();

        while (x-- > 0){
            int n = sc.nextInt();
            int [] arr1 = new int[n];
            int [] arr2 = new int[n];

            for(int i=0; i<n; i++){
                arr1[i] = sc.nextInt();
            }
            for (int i=0; i<n; i++){
                arr2[i] = sc.nextInt();
            }

            int diff = -1;
            boolean got = false;
            for(int i=0; i<n; i++){
                if(arr2[i] != 0){
                    diff = arr1[i] - arr2[i];
                    got = true;
                }
            }
            if(!got){
                System.out.println("YES");
                continue;
            }
//            boolean check = false;
            boolean skip = false;
            for(int i=0; i<n; i++){
                if(arr2[i] == 0){
                    continue;
                }

                int temp = arr1[i] - arr2[i];
                if(temp < 0){
                    System.out.println("NO");
                    skip = true;
                    break;
                }
                else{
                    if(temp != diff){
                        System.out.println("NO");
                        skip = true;
                        break;
                    }
                }
            }
            if(skip){
                continue;
            }
            for(int i=0; i<n; i++){
                if(arr2[i] != 0){
                    continue;
                }

                int temp = arr1[i];
                if(arr1[i] > diff){
                    System.out.println("NO");
                    skip = true;
                    break;
                }
            }
            if(skip){
                continue;
            }
            System.out.println("YES");
        }
    }
}
