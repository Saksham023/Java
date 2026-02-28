package abcd;

import java.util.Arrays;

public class Assign_Cookies {
    public static void main(String[] args) {

    }

    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int i=g.length-1,j=s.length-1;
        int ans = 0;
        while(i>=0 && j>=0){
            if(s[j] >= g[i]){
                ans++;
                i--;
                j--;
            }

            else{
                i--;
            }
        }
        return ans;
//        for(int i=0; i<(Math.min(gs,ss)); i++){
//
//        }
    }
}
