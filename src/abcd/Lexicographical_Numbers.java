package abcd;

import java.util.ArrayList;
import java.util.List;

public class Lexicographical_Numbers {
    public static void main(String[] args) {

    }

    class Solution {
        public List<Integer> lexicalOrder(int n) {
            List<Integer> list = new ArrayList<>();
            func(0, n, list);
            return list;
        }

        public void func(int curr, int end, List<Integer> list){
            if(curr > end){
                return;
            }
            if(curr>0){
                list.add(curr);
            }

            int i=0;
            if(curr==0){
                i=1;
            }
            for(; i<=9; i++){
                func(curr*10 + i, end, list);
            }
        }
    }
}
