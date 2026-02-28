package abcd;

import java.util.ArrayList;
import java.util.HashSet;

public class Unique_Morse_Code_Words {
    public static void main(String[] args) {

    }

    public int uniqueMorseRepresentations(String[] words) {
        String [] arr = {".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};
        HashSet<String> list = new HashSet<>();
        for (String str : words) {
            StringBuilder code = new StringBuilder();
            for (int j = 0; j < str.length(); j++) {
                String temp = arr[str.charAt(j) - 'a'];
                code.append(temp);
            }
            list.add(code.toString());
        }
        return list.size();
    }



    // Slower
//    public int uniqueMorseRepresentations(String[] words) {
//        String [] arr = {".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};
//        ArrayList<String> list = new ArrayList<>();
//        for (String str : words) {
//            StringBuilder code = new StringBuilder();
//            for (int j = 0; j < str.length(); j++) {
//                String temp = arr[str.charAt(j) - 'a'];
//                code.append(temp);
//            }
//            boolean x = true;
//            for (String s : list) {
//                if (code.toString().equals(s)) {
//                    x = false;
//                    break;
//                }
//            }
//            if (x) {
//                list.add(code.toString());
//            }
//        }
//        return list.size();
//    }
}
