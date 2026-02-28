package CodeForces12Jun;

import java.util.HashMap;
import java.util.Scanner;

public class third {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        while (t-- > 0){
            int n = sc.nextInt();

            String s1 = sc.next();
            String s2 = sc.next();

            HashMap<Character, Integer> map = new HashMap<>();

            for(int i=0; i<s1.length(); i++){
                map.put(s1.charAt(i), map.getOrDefault(s1.charAt(i), 0) + 1);
            }

            boolean done = false;
            for(int i=0; i<s2.length(); i++){
                char ch = s2.charAt(i);

                if(!map.containsKey(ch)){
                    System.out.println("NO");
                    done = true;
                    break;
                }
                else{
                    map.put(ch, map.get(ch) - 1);
                }

                if(map.get(ch) == 0){
                    map.remove(ch);
                }
            }
            if (done){
                continue;
            }

            int pre_a = -2;
            int no_b = 0;

            boolean ans = true;
            for(int i=0; i<s1.length(); i++){
                boolean mapped = false;
                if(s2.charAt(i) == 'a'){
                    if((i - pre_a - 1) == no_b){
                        pre_a = -1;
                        no_b = 0;
                    }
                    else if(s1.charAt(i) == 'a'){
                        mapped = true;
                    }
                    else{
                        System.out.println("NO");
                        ans = false;
                        break;
                    }
                }
                if(s1.charAt(i)=='a' && !mapped){
                    pre_a = i;
                    no_b = 0;
                }
                if(s1.charAt(i)=='b'){
                    no_b++;
                }
            }

            if(!ans){
                continue;
            }

            int pre_c = s1.length()+1;
            no_b = 0;

            for(int i=s1.length()-1; i>=0; i--){
                boolean mapped = false;
                if(s2.charAt(i) == 'c'){
                    if((pre_c - i - 1) == no_b){
                        pre_c = s1.length();
                        no_b = 0;
                    }
                    else if(s1.charAt(i) == 'c'){
                        mapped = true;
                    }
                    else{
                        System.out.println("NO");
                        ans = false;
                        break;
                    }
                }
                if(s1.charAt(i)=='c' && !mapped){
                    pre_c = i;
                    no_b = 0;
                }
                if(s1.charAt(i)=='b'){
                    no_b++;
                }
            }

            if(ans){
                System.out.println("YES");
            }

        }
    }


}





//        while (t-- > 0){
//            int n = sc.nextInt();
//
//            String s1 = sc.next();
//            String s2 = sc.next();
//
//            char [] arr1 = s1.toCharArray();
//
//            boolean ans = true;
//            for(int i=0; i<n; i++){
//                if(arr1[i] == s2.charAt(i)){
//                    continue;
//                }
//
//                if(i==(n-1)){
//                    System.out.println("NO");
//                    ans = false;
//                    break;
//                }
//
//                if(arr1[i] == 'c'){
//                    System.out.println("NO");
//                    ans = false;
//                    break;
//                }
//                if(arr1[i] == 'a' && s1.charAt(i+1)!='b'){
//                    System.out.println(i);
//                    System.out.println("NO");
//                    ans = false;
//                    break;
//                }
//                if (arr1[i] == 'b' && s1.charAt(i + 1) != 'c') {
////                    System.out.println(i);
//                    System.out.println("NO");
//                    ans = false;
//                    break;
//                }
//
//                if(arr1[i] == 'a' && s2.charAt(i)=='b'){
//                    arr1[i] = 'b';
//                    arr1[i+1] = 'a';
//
//                    continue;
//                }
//                else if(arr1[i] == 'a' && s2.charAt(i)!='b'){
//                    System.out.println("NO");
//                    ans = false;
//                    break;
//                }
//
//                if(arr1[i] == 'b' && s2.charAt(i)=='c'){
//                    arr1[i] = 'c';
//                    arr1[i+1] = 'b';
//
//                    continue;
//                }
//                else if(arr1[i] == 'b' && s2.charAt(i)!='c'){
//                    System.out.println("NO");
//                    ans = false;
//                    break;
//                }
//            }
//            if (ans){
//                System.out.println("YES");
//            }