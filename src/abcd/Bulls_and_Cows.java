package abcd;

import Lec41.P;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class Bulls_and_Cows {
    public static void main(String[] args) {

    }

    public String getHint(String secret, String guess) {
        int a =0, b=0;
        int [] arr1 = new int[10];
        int [] arr2 = new int[10];

        for(int i=0; i<secret.length(); i++){
            if(secret.charAt(i) == guess.charAt(i)){
                a++;
            }
            else{
                arr1[secret.charAt(i) - '0']++;
                arr2[guess.charAt(i) - '0']++;
            }
        }
        for(int i=0; i<10; i++){
            b += Math.min(arr1[i], arr2[i]);
        }
        return a+"A"+b+"B";
    }

//    public String getHint(String secret, String guess) {
//        HashMap<Character, HashSet<Integer>> map = new HashMap<>();
//        for(int i=0; i<secret.length(); i++){
//            char ch = secret.charAt(i);
//            HashSet<Integer> temp;
//            if(map.containsKey(ch)){
//                temp = map.get(ch);
//            }
//            else{
//                temp = new HashSet<>();
//            }
//            temp.add(i+1);
//            map.put(ch, temp);
//        }
//        int bull=0, cow=0;
//        ArrayList<Integer> arrr = new ArrayList<>();
//        for(int i=0; i<guess.length(); i++){
//            if(arrr.contains(i)){
//                continue;
//            }
//            char ch = guess.charAt(i);
//            if(map.containsKey(ch)){
//                HashSet<Integer> temp = map.get(ch);
//                if(temp.contains(i+1)){
//                    temp.remove(i+1);
//                    bull++;
//                }
//                else{
//                    ArrayList<Integer> list = new ArrayList<>();
//                    for (int pos : temp) {
//                        if (guess.charAt(pos - 1) == ch) {
//                            bull++;
//                            arrr.add(pos-1);
//                            list.add(pos);
////                            System.out.println("YES");
//                        }
//                    }
//                    for (Integer integer : list) {
//                        temp.remove(integer);
//                    }
//
//                    if(temp.size() > 0){
//                        int a = 0;
//                        for(int pos : temp){
//                            a = pos;
//                            break;
//                        }
//                        temp.remove(a);
////                        System.out.println(ch);
//                        cow++;
//                    }
//                }
//            }
//        }
//        return bull+"A"+cow+"B";
//    }
}
