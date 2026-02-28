package abcd;

import java.util.Scanner;

public class Longest_K_Unique_Character_Substrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t--   > 0){
            String str = sc.next();
            int uni = sc.nextInt();

            int ans = -1;
            int diff = 0;
            int [] freq = new int[256];

            int si=0;;
            for(int ei=0; ei<str.length(); ei++){
                char ch = str.charAt(ei);
                freq[ch]++;
                if(freq[ch]==1){
                    diff++;
                }

                while (diff > uni && si<=ei){
                    freq[str.charAt(si)]--;
                    if(freq[str.charAt(si)] == 0){
                        diff--;
                    }
                    si++;
                }

                if(diff==uni){
                    ans = Math.max(ans, (ei-si+1));
                }
            }

            System.out.println(ans);
        }
    }
}
