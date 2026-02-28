package abcd;

import java.util.HashMap;

public class Minimum_Window_Substring {
    public static void main(String[] args) {

    }

    class Solution {
        public String minWindow(String s, String t) {
            HashMap<Character, Integer> freqs = new HashMap<>();
            HashMap<Character, Integer> freqt = new HashMap<>();

            for(int i=0; i<t.length(); i++){
                char ch = t.charAt(i);
                freqt.put(ch, freqt.getOrDefault(ch, 0) + 1);
            }

            int count = 0;
            boolean got_ans = false;
            int si = 0;
            int ans = Integer.MAX_VALUE;
            int ans_si=-1;
            int ans_ei=-1;

            for(int ei=0; ei<s.length(); ei++){
                char ch = s.charAt(ei);
                freqs.put(ch, freqs.getOrDefault(ch, 0)+1);
                if(!freqt.containsKey(ch) || freqt.get(ch) >= freqs.get(ch)){
                    count++;
                }

                if(count==t.length()){

                    while ((!freqt.containsKey(s.charAt(si))) || (freqs.get(s.charAt(si)) < freqt.get(s.charAt(si)) && si<=ei)){
                        freqs.put(s.charAt(si), freqs.get(s.charAt(si)) - 1);
                        si++;
                    }

                    if(ans > (ei-si+1)){
                        ans = (ei-si+1);
                        ans_si = si;
                        ans_ei = ei;
                        got_ans = true;
                    }
                }
            }

            if(!got_ans){
                return "";
            }
            return s.substring(ans_si, ans_ei+1);
        }
    }
}
