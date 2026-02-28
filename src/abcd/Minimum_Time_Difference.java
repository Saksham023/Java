package abcd;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Minimum_Time_Difference {
    public static void main(String[] args) {
//        List<String> list = new ArrayList<>();
//        list.add("23:59");
//        list.add("00:00");
//        list.add("00:15");
//        list.add("00:10");
//        findMinDifference(list);

    }

    public static int findMinDifference(List<String> timePoints) {
        List<int []> list = new ArrayList<>();
        for(String str : timePoints){
            String t1 = str.substring(0,2);
            int t = Integer.parseInt(t1);
            String temp = str.substring(3,5);
            int tem = Integer.parseInt(temp);
            int [] arr = {t, tem};
            list.add(arr);
        }

        Collections.sort(list, new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                if(o1[0] > o2[0]){
                    return 1;
                }
                else if(o1[0] == o2[0]){
                    return Integer.compare(o1[1], o2[1]);
                }
                else{
                    return -1;
                }
            }
        });


        int ans = Integer.MAX_VALUE;

        for(int i=0; i<list.size()-1; i++){
            int hour = 60*(list.get(i+1)[0] - list.get(i)[0]);
            int minu = list.get(i+1)[1] - list.get(i)[1];
            int temp = hour+minu;
            if(temp < ans){
                ans = temp;
            }
        }
        int hl = 60*(24-list.get(list.size()-1)[0]);
        int last = list.get(list.size()-1)[1];
        int l = hl-last;
        System.out.println(l);
//
        int h1 = 60*list.get(0)[0];
        int one = list.get(0)[1];
        int o = h1+one;
        System.out.println(o);
        int sum = l+o;
        if(sum < ans){
            ans =sum;
        }

        return ans;
    }
}
