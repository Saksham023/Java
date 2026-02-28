package Leetcode11Jun;

import java.util.Arrays;

public class Successful_Pairs_of_Spells_and_Potions {
    public static void main(String[] args) {

    }

    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        Arrays.sort(potions);

        int [] ans = new int[spells.length];
//        Arrays.fill(ans, -1);

        int len = potions.length;;
        for(int i=0; i<spells.length; i++){
            int lo = 0;
            int hi = len-1;

            while (lo<=hi){
                int mid = (lo) + (hi-lo)/2;

                if((long) spells[i] *potions[mid] >= success){
                    ans[i] = len-mid;
                    hi = mid-1;
                }
                else{
                    lo = mid+1;
                }
            }
        }

        return ans;
    }
}
