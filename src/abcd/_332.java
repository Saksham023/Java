package abcd;

import jdk.swing.interop.SwingInterOpUtils;

import java.util.*;

public class _332 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String wrong = sc.next();
        String right = sc.next();

        int i = 0;
        int j = 0;
        int idxB = -1;
        int ans = 0;


        while(i<wrong.length() && j<right.length()){
//            System.out.println(i+"  "+j);
            if(wrong.charAt(i) == 'B'){
                idxB = i;
            }

            if(wrong.charAt(i) == right.charAt(j)) {
                if(i!=j && wrong.charAt(i)=='A'){
                    if(idxB < i && idxB > j){
                        System.out.println("-1");
                        return;
                    }
                    ans++;
//                    System.out.println(i+" "+j);
                }
                i++;
                j++;
            }
            else if(wrong.charAt(i) == 'A'){
                System.out.println("-1");
                return;
            }
            else if(right.charAt(j) == 'A'){
                if(wrong.charAt(i) == 'B'){
                    System.out.println("-1");
                    return;
                }
                else{
                    i++;
                }
            }
            else{
                i++;
                j++;
            }
        }

        i = wrong.length()-1;
        j = right.length()-1;
        int idxA = wrong.length();

        while(i>=0 && j>=0){
//            System.out.println(i+"  "+j);
            if(wrong.charAt(i) == 'A'){
                idxA = i;
            }

            if(wrong.charAt(i) == right.charAt(j)) {
                if(i!=j && wrong.charAt(i)=='B'){
                    if(idxA > i && idxA < j){
                        System.out.println("-1");
                        return;
                    }
                    ans++;
//                    System.out.println(i+" "+j);
                }
                i--;
                j--;
            }
            else if(wrong.charAt(i) == 'B'){
                System.out.println("-1");
                return;
            }
            else if(right.charAt(j) == 'B'){
                if(wrong.charAt(i) == 'A'){
                    System.out.println("-1");
                    return;
                }
                else{
                    i--;
                }
            }
            else{
                i--;
                j--;
            }
        }

        System.out.println(ans);
    }
}