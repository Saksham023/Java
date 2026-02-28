import java.util.*;
public class test {
    public static void main(String[] args) {
        // TODO Auto-generated method stub

        Scanner sc = new Scanner(System.in);
        String str = sc.next();

        int ans = twin_count(str.charAt(0),str.charAt(1), str.substring(2));
        System.out.println(ans);
    }

    private static int twin_count(char c1, char c2, String str) {
        // TODO Auto-generated method stub\else
        if(str.length()==0)
        {
            return 0;
        }
        else if(str.length()==1)
        {
            char ch1 = str.charAt(0);
            if(c1==ch1)
            {
                return 1;
            }
            else
            {
                return 0;
            }
        }
        else  {
            char ch1 = str.charAt(0);
            char ch2 = str.charAt(1);
            int ans = 0;
            if(c1==ch1&&c2==ch2)
            {
                ans = twin_count(ch1,ch2,str.substring(2))+2;
            }
            else if(c1==ch1||c2==ch2)
            {
                ans = twin_count(ch1,ch2,str.substring(2))+1;
            }
            else
            {
                ans = twin_count(ch1,ch2,str.substring(2));
            }
            return ans;
        }


    }

}