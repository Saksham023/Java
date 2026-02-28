package abcd;

import java.nio.file.FileAlreadyExistsException;
import java.util.ArrayList;
import java.util.List;

public class Repeated_String_Match {
    public static void main(String[] args) {

    }

    public int repeatedStringMatch(String a, String b) {
        StringBuilder str = new StringBuilder(a);
        int max = (b.length()/a.length()) + 2;
        int count = 1;
        for(int i=1; i<=max; i++){
            int idx = str.indexOf(b);
            if(idx != -1){
                return count;
            }
            str.append(a);
            count++;
        }
        return -1;
    }










    // Slower Solution
//    public int repeatedStringMatch(String a, String b) {
//        char ch = b.charAt(0);
//        ArrayList<Integer> list = getIndex(a, ch);
//        for(int i=0; i<list.size(); i++){
//            int count = 1;
//            int idx = list.get(i);
//            boolean pri = true;
//            for(int j=0; j<b.length(); j++){
//                if(a.charAt(idx) != b.charAt(j)){
//                    pri = false;
//                    break;
//                }
//                if(j!=0 && idx==0){
//                    count++;
//                }
//                idx++;
//                if(idx == a.length()){
//                    idx = 0;
//                }
//            }
//            if(pri){
//                return count;
//            }
//        }
//        return -1;
//    }
//
//    public ArrayList<Integer> getIndex(String str, char ch){
//        ArrayList<Integer> list = new ArrayList<>();
//        for(int i=0; i<str.length(); i++){
//            if(str.charAt(i) == ch){
//                list.add(i);
//            }
//        }
//        return list;
//    }
}
