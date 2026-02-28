package abcd;

import java.util.Arrays;

public class Boats_to_Save_People {
    public static void main(String[] args) {

    }


    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);

        int si = 0;
        int ei = people.length-1;
        int ans = 0;

        while(ei>=si){
            if(people[ei] + people[si] <= limit){
                si++;
                ei--;
                ans++;
            }
            else{
                ei--;
                ans++;
            }
        }

        return ans;
    }

}
