package Lec43;

import java.util.Stack;

public class Next_greater_Element {
    public static void main(String[] args) {
        int [] arr = {11,9,13,21,3};
        func(arr);
    }


    public static void func(int [] arr){
        int [] ans = new int[arr.length];
        Stack<Integer> s = new Stack<>();

        for(int i=0; i< arr.length; i++){
            while(!s.isEmpty() && arr[s.peek()] < arr[i]){
                ans[s.pop()] = arr[i];
            }

            s.push(i);
        }

        for(int i=0; i<ans.length; i++){
            System.out.println(arr[i]+"--> "+ans[i]);
        }
    }

    public static void NGE(int [] arr){
        int [] ans = new int[arr.length];
        Stack<Integer> s = new Stack<>();

        for(int i=0; i<arr.length; i++){
            while (!s.isEmpty() && arr[i] > arr[s.peek()]){
                ans[s.pop()] = arr[i];
            }
            s.push(i);
        }


        while(!s.isEmpty()){
            ans[s.pop()] = -1;
        }

        for(int i=0; i<ans.length; i++){
            System.out.println(arr[i]+"--> "+ans[i]);
        }
    }
}
