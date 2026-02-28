package abcd;

import java.util.HashMap;
import java.util.HashSet;

public class Jump_Game_III {
    public static void main(String[] args) {

    }

    public boolean canReach(int[] arr, int start) {
          return func(arr, start, new HashSet<>());
    }

    public boolean func(int [] arr, int start, HashSet<Integer> visited){
        if(start < 0 || start>=arr.length){
            return false;
        }
        if(arr[start] == 0){
            return true;
        }
        if(visited.contains(start)){
            return false;
        }

        visited.add(start);
        boolean frwd = func(arr, start+arr[start], visited);
        boolean back = func(arr, start-arr[start], visited);
        visited.remove(start);

        return frwd || back;
    }
}
