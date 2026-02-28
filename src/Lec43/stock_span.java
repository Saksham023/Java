package Lec43;

import java.util.Stack;

public class stock_span {
    public static void main(String[] args) {
        int[] arr = {30, 35, 40, 38, 35};
        int[] arr1 = {30, 35, 40, 38, 35};
//        span(arr);
        alt(arr1);
    }

    public static void alt(int [] arr){
        int [] ans = new int[arr.length];
        ans[0] = 1;
        for(int i=1; i<arr.length; i++){
            if(arr[i] >= arr[i-1]){
                ans[i] = ans[i-1] + 1;
            }
            else{
                ans[i] = 1;
            }
        }

        for(int i=0; i<ans.length; i++){
            System.out.println(ans[i]);
        }
    }

    public static void span(int [] arr){
        int [] ans = new int[arr.length];
        Stack<Integer> s = new Stack<>();
        for(int i=0; i<arr.length; i++){
            // Currnt element span calculate
            while(!s.isEmpty() && arr[i]>arr[s.peek()]){
                s.pop();
            }
            if(s.isEmpty()){
                ans[i] = i+1;
            }
            else{
                ans[i] = i-s.peek();
            }

            // push ye kisi aur ka spna banega
            s.push(i);
        }

        for(int i=0; i<ans.length; i++){
            System.out.println(ans[i]);
        }
    }








//     Wrong Ans
//    public static void span(int [] arr){
//        int [] ans = new int[arr.length];
//        Stack<Integer> s=  new Stack<>();
//        s.push(arr[0]);
//        ans[0] = 1;
//        for(int i=1; i<arr.length; i++){
//            if(s.peek() > arr[i]){
//                while(!s.isEmpty()){
//                    s.pop();
//                }
//            }
//            s.push(arr[i]);
//            ans[i] = s.size();
//        }
//
//        for(int i=0; i<arr.length; i++){
//            System.out.println(ans[i]);
//        }
//    }
}
