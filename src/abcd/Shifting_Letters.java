package abcd;

public class Shifting_Letters {
    class Solution {
        public String shiftingLetters(String s, int[] shifts) {
            int sum = 0;
            char [] arr = new char[s.length()];
//            for(int i=0; i< shifts.length; i++){
//                shifts[i] = shifts[i]%26;
//                sum += shifts[i];
//            }
//
//            for(int i=0; i<s.length(); i++){
//                int asci = (s.charAt(i) - 'a' + sum)%26 + 97;
//                ans += (char)asci;
//                sum -= shifts[i];
//            }

            for(int i=s.length()-1; i>=0; i--){
                sum = (sum+shifts[i])%26;
                int asci = (s.charAt(i) - 'a' + sum)%26 + 97;
                arr[i] = (char)asci;
            }

            return new String(arr);
        }
    }
}
