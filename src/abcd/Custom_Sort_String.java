package abcd;

import java.util.Arrays;
import java.util.HashMap;

public class Custom_Sort_String {
    public static void main(String[] args) {

    }

    public String customSortString(String order, String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        StringBuilder ans = new StringBuilder();

        for(int i=0; i<order.length(); i++){
            char ch = order.charAt(i);
            if(map.containsKey(ch)){
                int count = map.get(ch);
                map.remove(ch);
                while(count-- > 0){
                    ans.append(ch);
                }
            }
        }

        for(char ch : map.keySet()){
            int count = map.get(ch);
            while(count-- > 0){
                ans.append(ch);
            }
        }

        return ans.toString();
    }



//    public String customSortString(String order, String s) {
//        HashMap<Character, Integer> map = new HashMap<>();
//        for(int i=0; i<order.length(); i++){
//            map.put(order.charAt(i), i);
//        }
//
//        char [] arr = s.toCharArray();
//
//        for(int i=1; i<arr.length; i++){
//            for(int j=0; j<arr.length-i; j++){
//                int n = map.getOrDefault(arr[j], order.length());
//                int m = map.getOrDefault(arr[j+1], order.length());
//
//                if(n > m){
//                    char temp = arr[j];
//                    arr[j] = arr[j+1];
//                    arr[j+1] = temp;
//                }
//            }
//        }
//
//        return new String(arr);
//    }
}
