package devrev;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class ques_two {
    public static void main(String[] args) {
        int [] arr = {-3,0,2,1};
        System.out.println(func(arr));
    }

    public static int func(int [] arr){
        int posi = 0;
        int sum = 0;
        ArrayList<Integer> list = new ArrayList<>();
        for(int n : arr){
            if(n>0){
                posi++;
                sum += n;
            }
            else{
                list.add(n);
            }
        }

        Collections.sort(list, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2-o1;
            }
        });

        for(int n : list){
            sum += n;
            if(sum>0){
                posi++;
            }
            else{
                break;
            }
        }

        return posi;
    }
}
