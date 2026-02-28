package devrev;

import java.util.Arrays;

public class ques1 {
    public static void main(String[] args) {

    }

    public static int func(int [] answered, int [] needed, int canSolve){
        for(int i=0; i<needed.length; i++){
            needed[i] -= answered[i];
        }
        Arrays.sort(needed);

        int ans = 0;
        for(int i=0; i<needed.length; i++){
            if(canSolve >= needed[i]){
                ans++;
                canSolve -= needed[i];
            }
            else{
                break;
            }
        }
        return ans;
    }
}