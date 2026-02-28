package abcd;

import java.util.HashSet;

public class ques2 {
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5,6,-1,-2,-3,-4,-5,-6,-7,-78};
//        int [] arr = {3,0,-1,-3,2,-2,-6,2,-5,0};
        System.out.println(func(arr));
    }

    public static int func(int [] arr){
        HashSet<Integer> set = new HashSet<>();
        for(int i=0; i<arr.length; i++){
            set.add(arr[i]);
        }

        int i = -1;
        while (true){
            if(!set.contains(i)){
                return i;
            }
            i--;
        }
    }
}
