package abcd;

import java.util.ArrayList;
import java.util.List;

public class Positions_of_Large_Groups {
    public static void main(String[] args) {

    }

    public List<List<Integer>> largeGroupPositions(String s) {
        List<List<Integer>> ans = new ArrayList<>();
        char curr = s.charAt(0);
        int start = 0;
        int end;
        for(int i=1; i<s.length(); i++){
            if(s.charAt(i) != curr){
                end = i-1;
//                System.out.println(start + " " + end);
                if(end-start >= 2){
                    List<Integer> list = new ArrayList<>();
                    list.add(start);
                    list.add(end);
                    ans.add(list);
                }
                start = i;
                curr = s.charAt(i);
            }
        }
        end = s.length()-1;
        if(end-start >= 2){
            List<Integer> list = new ArrayList<>();
            list.add(start);
            list.add(end);
            ans.add(list);
        }
        return ans;
    }
}
