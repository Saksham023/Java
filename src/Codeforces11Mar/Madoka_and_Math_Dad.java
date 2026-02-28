package Codeforces11Mar;

import java.util.Scanner;

public class Madoka_and_Math_Dad {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            if(n==1 || n==2){
                System.out.println(n);
                continue;
            }
            StringBuilder ans = new StringBuilder();
            int sum = 0;
            int count = 0;
            if(n%3==0){
                while(sum != n){
                    if(count%2==0){
                        ans.append(2);
                        sum += 2;
                    }
                    else{
                        ans.append(1);
                        sum += 1;
                    }
                    count++;
                }
                System.out.println(ans);
            }

            else if(n%3==1){
                while(sum != n){
                    if(count%2==0){
                        ans.append(1);
                        sum += 1;
                    }
                    else{
                        ans.append(2);
                        sum += 2;
                    }
                    count++;
                }
                System.out.println(ans);
            }

            else{
                while(sum != n){
                    if(count%2==0){
                        ans.append(2);
                        sum += 2;
                    }
                    else{
                        ans.append(1);
                        sum += 1;
                    }
                    count++;
                }
                System.out.println(ans);
            }
//            if(n%2!=0){
//                while(sum != n){
//                    if(count%2==0){
//                        ans.append(2);
//                        sum += 2;
//                    }
//                    else{
//                        ans.append(1);
//                        sum += 1;
//                    }
//                    count++;
//                }
//            }
//            else{
//                while(sum != n){
//                    if(count%2==0){
//                        ans.append(1);
//                        sum += 1;
//                    }
//                    else{
//                        ans.append(2);
//                        sum += 2;
//                    }
//                    count++;
//                }
//            }
//            System.out.println(ans);
        }
    }
}
