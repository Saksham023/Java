package hackathon;

import java.util.Scanner;

public class third {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int a = func(s.charAt(0), s.charAt(1), s.substring(2));
        System.out.println(a);
    }

    private static int func(char char1, char char2, String s) {
        if(s.length()==0)
        {
            return 0;
        }

        if(s.length()==1) {
            char c1 = s.charAt(0);
            if (char1 == c1) {
                return 1;
            } else {
                return 0;
            }
        }
            char c1 = s.charAt(0);
            char c2 = s.charAt(1);
            int ans = 0;
            if(char1==c1&&char2==c2)
            {
                ans = func(c1,c2,s.substring(2))+2;
            }
            else if(char1==c1||char2==c2)
            {
                ans = func(c1,c2,s.substring(2))+1;
            }
            else
            {
                ans = func(c1,c2,s.substring(2));
            }
            return ans;
    }
}
