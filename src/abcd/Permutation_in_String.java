package abcd;

public class Permutation_in_String {
    class Solution {
        public boolean checkInclusion(String s1, String s2) {
            if(s2.length() < s1.length()){
                return false;
            }
            int [] s1freq = new int[26];
            for(int i=0; i<s1.length(); i++){
                s1freq[s1.charAt(i) - 'a']++;
            }

            for(int i=0; i<=(s2.length()-s1.length()); i++){
                int [] map2 = new int[26];
                for(int j=0; j<s1.length(); j++){
                    map2[s2.charAt(i+j) - 'a']++;
                }
                if(isEqual(s1freq, map2)){
                    return true;
                }
            }

            return false;
        }

        private boolean isEqual(int[] s1freq, int[] map2) {
            for(int i=0; i<s1freq.length; i++){
                if(s1freq[i] != map2[i]){
                    return false;
                }
            }
            return true;
        }
    }
}
