package Interview_Sheet;

import Lec41.P;

import java.util.ArrayList;
import java.util.Stack;

public class Remove_K_Digits {
    public static void main(String[] args) {

    }

    public String removeKdigits(String num, int k) {
        ArrayList<Integer> list = new ArrayList<>();
        int count = 0;
        Stack<Integer> s = new Stack<>();
        int [] arr = new int[num.length()];
        for(int i=0; i<num.length(); i++){
            arr[i] = num.charAt(i) - '0';
        }
        int idx = 0;

        while (idx < num.length()){
            if(s.isEmpty() || (arr[idx])>=(arr[s.peek()]) || count>=k){
//            if(s.isEmpty() || (num.charAt(idx)-'0')>=(num.charAt(s.peek())-'0') || count>=k){
                s.push(idx);
                idx++;
            }
            else{
                s.pop();
                count++;
            }
//            System.out.println(s);
        }

        while (!s.isEmpty() && count<k){
            list.add(s.pop());
            count++;
        }

        StringBuilder ans = new StringBuilder();
        while (!s.isEmpty()){
            int temp = arr[s.pop()];
            ans.insert(0, temp);
        }
        int i = 0;
        while (ans.length()>1 && ans.charAt(i)=='0'){
            ans = new StringBuilder(ans.substring(1));
        }
        if(ans.length()==0){
            return "0";
        }

//        System.out.println(s);

        return ans.toString();
    }
}
