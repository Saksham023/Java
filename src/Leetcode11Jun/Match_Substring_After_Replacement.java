package Leetcode11Jun;

import Lec41.C;

import java.util.ArrayList;
import java.util.HashMap;

public class Match_Substring_After_Replacement {
    public static void main(String[] args) {
        String s = "fool3e7bar";
        String sub = "leet";
        char [][] mappings = {{'e','3'},{'t','7'},{'t','8'}};
        System.out.println(matchReplacement(s, sub, mappings));
    }



    public static boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character, ArrayList<Character>> map = new HashMap<>();
        for(int i=0; i<mappings.length; i++){
            char ch = mappings[i][0];
            if(map.containsKey(ch)){
                map.get(ch).add(mappings[i][1]);
            }
            else{
                ArrayList<Character> temp_list = new ArrayList<>();
                temp_list.add(mappings[i][1]);
                map.put(ch, temp_list);
            }
        }

        int n = s.length();
        int m = sub.length();

        for(int i=0; i<=(n-m); i++){
            boolean ans = true;
            for(int j=0; j<m; j++){
//                boolean a = true;
                if(s.charAt(i+j) == sub.charAt(j)){
                    continue;
                }
                ArrayList<Character> list = map.get(sub.charAt(j));
                boolean find = false;
                if(list!=null){
                    for(int z=0; z< list.size(); z++){
                        if(s.charAt(i+j) == list.get(z)){
                            find = true;
                            break;
                        }
                    }
                }
                else{
                    ans = false;
                    break;
                }
                if(!find){
                    ans = false;
                    break;
                }
            }
            if(ans){
                return true;
            }
        }
        return false;
    }











    // wrong
//    public static boolean matchReplacement(String s, String sub, char[][] mappings) {
//        int len = sub.length();
//        HashMap<Character, ArrayList<Character>> map = new HashMap<>();
//        for (int i = 0; i < mappings.length; i++) {
//            char ch = mappings[i][0];
//            if (map.containsKey(ch)){
//                map.get(ch).add(mappings[i][1]);
//            }
//            else{
//                ArrayList<Character> li = new ArrayList<>();
//                li.add(mappings[i][1]);
//                map.put(ch, li);
//            }
//        }
////        System.out.println(map);
//        ArrayList<Integer> list = final_func(sub, map);
//
//        if(list.size() != 0){
////            System.out.println("YES");
////            System.out.println(list);
//            for(int i=0; i<list.size(); i++){
//                char ch = sub.charAt(list.get(i));
//                ArrayList<Integer> index_list = index(s, ch);
////                System.out.println(index_list);
//                if(index_list.size()==0){
//                    return false;
//                }
//
//                for(int j=0; j<index_list.size(); j++){
//                    int iddx = index_list.get(j);
//                    if(iddx+len > s.length()){
//                        continue;
//                    }
//                    String sub_str = s.substring(iddx, iddx+len);
////                    System.out.println(sub_str);
//                    if(func(sub_str, sub, map)){
//                        return true;
//                    }
//                }
//            }
//        }
//        else{
//            char ch1 = sub.charAt(0);
//            ArrayList<Integer> list_else = index(s, ch1);
//            for(int i=0; i<list_else.size(); i++){
//                int iddx = list_else.get(i);
//                if(iddx+len > s.length()){
//                    continue;
//                }
//                String sub_str = s.substring(iddx, iddx+len);
//                if(func(sub_str, sub, map)){
//                    return true;
//                }
//            }
//
//            ArrayList<Character> from_map = map.get(ch1);
//            for(int i=0; i< from_map.size(); i++){
//                char tep = from_map.get(i);
//                ArrayList<Integer> list_with_changes = index(s, tep);
//                for(int j=0; j<list_with_changes.size(); j++){
//                    int iddx = list_with_changes.get(j);
//                    if(iddx+len > s.length()){
//                        continue;
//                    }
//                    String sub_str = s.substring(iddx, iddx+len);
//                    if(func(sub_str, sub, map)){
//                        return true;
//                    }
//                }
//            }
//        }
//
////        System.out.println("YES");
//        return false;
//    }
//
//    public static boolean func(String s1, String s2, HashMap<Character, ArrayList<Character>> map){
//        int idx = 1;
//        while (idx < s1.length()){
//            boolean ret = true;
//            char ch1 = s1.charAt(idx);
//            if(ch1 == s2.charAt(idx)){
////                System.out.println(idx);
//                ret =false;
//                idx++;
//                continue;
//            }
//            ArrayList<Character> list = map.get(s2.charAt(idx));
//            if(list!=null){
//                for(int i=0; i<list.size(); i++){
//                    if(ch1 == list.get(i)){
//                        ret = false;
//                        break;
//                    }
//                }
//            }
//            if(ret){
//                return false;
//            }
//            idx++;
//        }
//        return true;
//    }
//
//    public static ArrayList<Integer> index(String str, char ch){
//        ArrayList<Integer> list = new ArrayList<>();
//
//        for(int i=0; i<str.length(); i++){
//            if(str.charAt(i) == ch){
//                list.add(i);
//            }
//        }
//
//        return list;
//    }
//
//    public static ArrayList<Integer> final_func(String str, HashMap<Character, ArrayList<Character>> map){
//        ArrayList<Integer> list = new ArrayList<>();
//
//        for(int i=0; i<str.length(); i++){
//            char ch = str.charAt(i);
//            if(!map.containsKey(ch)){
//                list.add(i);
//            }
//        }
//        return list;
//    }
}
