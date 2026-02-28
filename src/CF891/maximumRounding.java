package CF891;

import Lec41.P;

import java.util.Arrays;
import java.util.Scanner;

public class maximumRounding {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        for(int q=0; q<t; q++){
            String str = sc.next();
            System.out.println(func(str));
        }
    }

    public static String func(String str){
//        System.out.println(str);
        char [] arr = str.toCharArray();

        StringBuilder sb = new StringBuilder();
        boolean canInc = false;
        int idx = -1;

        for(int i=0; i<arr.length; i++){
            if(arr[i] >= '5'){
                idx = i;
                canInc = true;
                break;
            }
            sb.append(arr[i]);
        }
        if(!canInc){
            return str;
        }
        else{
            if(idx == 0){
                return '1' +
                        "0".repeat(arr.length);
            }
            else{
//                System.out.println(add(sb));
                String sss = add(sb) +
                        "0".repeat(arr.length - idx);

                return func(sss);
            }
        }


    }

    public static String add(StringBuilder sb){
        char [] arr = sb.toString().toCharArray();
        for(int i=(arr.length-1); i>=0; i--){
            if(arr[i] == '9'){
                arr[i] = '0';
            }
            else{
                arr[i] = (char)(arr[i] + 1);
                break;
            }
        }

        return String.valueOf(arr);
    }
}
