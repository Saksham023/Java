package abcd;

public class Valid_Palindrome_II {
    public static void main(String[] args) {

    }

    class Solution {
        public boolean validPalindrome(String s) {
            return func(s, 0, s.length()-1, false);
        }

        public boolean func(String str, int si, int ei, boolean skipped){
            if(si>=ei){
                return true;
            }

            if(str.charAt(si) != str.charAt(ei)){
                if(skipped){
                    return false;
                }
                else{
                    boolean si_skip = func(str, si+1, ei, true);
                    boolean ei_skip = func(str, si, ei-1, true);

                    return si_skip || ei_skip;
                }
            }
            else{
                return func(str, si+1, ei-1, skipped);
            }
        }
    }
}
