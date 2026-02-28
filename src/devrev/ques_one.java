package devrev;

import java.util.Arrays;
import java.util.HashSet;

public class ques_one {
    public static void main(String[] args) {
        int [] x = {1,1,1,1,1};
        int [] y = {1,4,7,10,13};
        System.out.println(func(x,y));
    }

    public static int func(int [] x, int [] y){
        int ans = Integer.MAX_VALUE;
        for(int i=0; i<y.length; i++){
            int temp = ans(x,y,i);
            ans = Math.min(ans, temp);
        }
        return ans;
    }

    public static int ans(int [] arrx, int [] arry, int idx){
        int x = arrx[idx];
        int y = arry[idx];
        int ans = 0;
        for(int ny : arry){
            ans += Math.abs(ny-y);
        }

        Arrays.sort(arrx);

        for(int i=1; i<arrx.length; i++){
            if(arrx[i] != arrx[i-1]){
                ans += (arrx[i] - arrx[i-1]-1);
            }
            else{
                ans += Math.min(i, arrx.length-i);
                if(idx==2){
                    System.out.println(ans);
                }
            }
        }

        return ans;
    }
}
