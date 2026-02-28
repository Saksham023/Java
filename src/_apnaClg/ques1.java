package _apnaClg;

import java.util.ArrayList;
import java.util.Collections;

public class ques1 {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(4);
        arr.add(3);
        arr.add(1);

//        arr.add(9);
//        arr.add(9);
        System.out.println(func(arr));
    }

    public static int func(ArrayList<Integer> arr){
        int days = 0;
        int troops=0;
        int rate =1;
        Collections.sort(arr);
        int idx=0;

        while (arr.size()>0){
//            System.out.println(arr);

            while (troops < arr.get(idx)){
                troops += rate;
                days++;
            }
//            System.out.println(troops);

            if(troops==arr.get(idx)){
                troops=0;
                rate++;
                arr.remove(idx);
            }
            else{
                int idx_rem = idx+1;
                int re = idx;
                while (idx_rem<arr.size() && arr.get(idx_rem) <= troops){
                    re = idx_rem;
                    idx_rem++;
                }
                troops=0;
                rate++;
                arr.remove(re);
            }
        }
        return days;
    }
}
