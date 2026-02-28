package abcd;

public class Longest_Substring_Without_Repeating_Characters {
    public static void main(String[] args) {

    }

    class Solution {
        public int lengthOfLongestSubstring(String s) {
            int si=0;
            int ei=0;
            int ans = 0;
            int [] freq = new int[256];

            while (ei < s.length()){
                char ch = s.charAt(ei);
                freq[ch]++;

                while (freq[ch]>1 && si<=ei){
                    freq[s.charAt(si)]--;
                    si++;
                }

                ans = Math.max(ans, (ei-si+1));
                ei++;
            }

            return ans;
        }
    }
}
