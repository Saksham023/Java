package abcd;

import java.util.ArrayList;

public class Occurrences_After_Bigram {
    public static void main(String[] args) {

    }

    public String[] findOcurrences(String text, String first, String second) {
        text = " "+text;
        first = " "+first+" ";
        second = " "+second+" ";
        int diff = first.length()-1;

        ArrayList<Integer> fir = new ArrayList<>();
        ArrayList<Integer> sec = new ArrayList<>();
        ArrayList<Integer> third = new ArrayList<>();

        int idx = text.indexOf(first);
        while (idx != -1){
            fir.add(idx);
            idx = text.indexOf(first, idx+1);
        }

        idx = text.indexOf(second);
        while (idx != -1){
            sec.add(idx);
            idx = text.indexOf(second, idx+1);
        }

        for(int n : fir){
            if(sec.contains(n+diff)){
                third.add(n+diff+second.length()-1);
            }
        }

        ArrayList<String> ans = new ArrayList<>();

        for(int n : third){
            if (n < text.length()) {
                int idx1 = n+1;
                while (idx1<text.length() && text.charAt(idx1)!=' '){
                    idx1++;
                }
                String te = text.substring(n+1, idx1);
                ans.add(te);
            }
        }

        String [] arr = new String[ans.size()];
        for(int i=0; i<arr.length; i++){
            arr[i] = ans.get(i);
        }

        return arr;
    }
}
