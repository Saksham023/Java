package CodeForces10Jun;

import java.util.Arrays;
import java.util.Scanner;

public class first {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0){
            int n = sc.nextInt();
            int m = sc.nextInt();
            int k = sc.nextInt();

            String s1 = sc.next();
            String s2 = sc.next();

            char [] arr1 = s1.toCharArray();
            char [] arr2 = s2.toCharArray();

            Arrays.sort(arr1);
            Arrays.sort(arr2);

            s1 = new String(arr1);
            s2 = new String(arr2);
//            System.out.println(s1);
//            System.out.println(s2);

            String ans = "";

            int temp = 0;
            int add = 0;
            while (s1.length()>0 && s2.length()>0){
                char c1 = s1.charAt(0);
                char c2 = s2.charAt(0);

                if(c1 > c2){
                    if(temp>=k && add==2){
                        ans += c1;
                        s1 = s1.substring(1);
                        add = 1;
                        continue;
                    }
                    if(add==2){
                        temp++;
                    }
                    else{
                        temp = 1;
                    }
                    ans += c2;
                    s2 = s2.substring(1);
                    add = 2;
                }
                else if(c1 < c2){
                    if(temp>=k && add==1){
                        ans += c2;
                        s2 = s2.substring(1);
                        add = 2;
                        continue;
                    }
                    if(add==1){
                        temp++;
                    }
                    else{
                        temp = 1;
                    }
                    ans += c1;
                    s1 = s1.substring(1);
                    add = 1;
                }
                else{
                    if(s1.length() < s2.length()){
                        if(temp>=k && add==1){
                            ans += c2;
                            s2 = s2.substring(1);
                            add = 2;
                            continue;
                        }
                        if(add==1){
                            temp++;
                        }
                        else{
                            temp = 1;
                        }
                        ans += c1;
                        s1 = s1.substring(1);
                        add = 1;
                    }
                    else{
                        if(temp>=k && add==2){
                            ans += c1;
                            s1 = s1.substring(1);
                            add = 1;
                            continue;
                        }
                        if(add==2){
                            temp++;
                        }
                        else{
                            temp = 1;
                        }
                        ans += c2;
                        s2 = s2.substring(1);
                        add = 2;
                    }
                }
            }

            System.out.println(ans);
        }
    }
}
