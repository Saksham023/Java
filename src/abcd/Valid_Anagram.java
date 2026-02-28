package abcd;

public class Valid_Anagram {
    public static void main(String[] args) {

    }

    class Solution {
        public boolean isAnagram(String s, String t) {
            if(s.length()!=t.length()){
                return false;
            }
            int [] freqs = new int[26];
//            int [] freqt = new int[26];

            for(int i=0; i<s.length(); i++){
                char ch = s.charAt(i);
                freqs[ch-'a']++;
            }

            for(int i=0; i<t.length(); i++){
                char ch = t.charAt(i);
                freqs[ch-'a']--;
                if(freqs[ch-'a'] < 0){
                    return false;
                }
            }

            for(int i=0; i<freqs.length; i++){
                if(freqs[i] != 0){
                    return false;
                }
            }

            return true;
        }
    }
}
