package abcd;

import java.util.Collections;
import java.util.Comparator;
import java.util.PriorityQueue;

public class Reorganize_String {
    public static void main(String[] args) {

    }

    public String reorganizeString(String s) {
        int max = (s.length()+1)/2;
        int [] arr = new int[26];
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            arr[ch-'a']++;
            if(arr[ch-'a'] > max){
                return "";
            }
        }
        PriorityQueue<Pair> des = new PriorityQueue<>(new Comparator<Pair>() {
            @Override
            public int compare(Pair o1, Pair o2) {
                return o2.freq - o1.freq;
            }
        });

        for(int i=0; i<arr.length; i++){
            if(arr[i] > 0){
                Pair p = new Pair();
                p.ch = (char)(i+'a');
                p.freq = arr[i];
                des.add(p);
            }
        }

        StringBuilder ans = new StringBuilder();

        while (des.size() > 1){
            Pair mostfreq = des.remove();
            char ch_most = mostfreq.ch;
            Pair nextfreq = des.remove();
            char ch_next = nextfreq.ch;

            ans.append(ch_most);
            ans.append(ch_next);

            if(arr[ch_most-'a'] - 1 > 0){
                arr[ch_most-'a']--;
                Pair p = new Pair();
                p.ch = ch_most;
                p.freq = arr[ch_most-'a'];
                des.add(p);
            }
            if(arr[ch_next-'a'] -1 > 0){
                arr[ch_next-'a']--;
                Pair p = new Pair();
                p.ch = ch_next;
                p.freq = arr[ch_next-'a'];
                des.add(p);

            }
        }

        if(!des.isEmpty()){
            ans.append(des.remove().ch);
        }

        return ans.toString();
    }

    public class Pair{
        char ch;
        int freq;
    }


}
