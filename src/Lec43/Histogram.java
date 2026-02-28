package Lec43;

import java.util.Stack;

public class Histogram {
    public static void main(String[] args) {
        int [] arr = {2,3,5,4,6,1,7};
//        System.out.println(histogram_NlogN(arr,0,arr.length-1));
        System.out.println(histogram(arr));
    }

    public static int histogram(int [] arr){
        int maxarea = 0;
        Stack<Integer> s = new Stack<>();
        int i=0;
        while (i<arr.length){
            if(s.isEmpty() || arr[i] > arr[s.peek()]){
                s.push(i);
                i++;
            }
            else{
                int hi = arr[s.pop()];
                int r = i;
                if(s.isEmpty()){
                    maxarea = Math.max(maxarea, hi*r);
                }
                else{
                    int l = s.peek();
                    maxarea = Math.max(maxarea, hi*(r-l-1));
                }
            }
//            System.out.println(s);
        }

        while (!s.isEmpty()){
            int hi = arr[s.pop()];
            int r = i;
//            System.out.println(i);
            if(s.isEmpty()){
                maxarea = Math.max(maxarea, hi*r);
            }
            else{
                int l = s.peek();
                maxarea = Math.max(maxarea, hi*(r-l-1));
            }
//            System.out.println(s);
        }
        return maxarea;

    }

    public static int histogram_NlogN(int [] arr, int si, int ei){
        if(si>ei){
            return 0;
        }
        int min = si;
        for(int i=si+1; i<=ei; i++){
            if(arr[min] > arr[i]){
                min = i;
            }
        }

        int curr_area = arr[min]*(ei-si+1);
        int left_area = histogram_NlogN(arr,si,min-1);
        int right_area = histogram_NlogN(arr,min+1,ei);

        return Math.max(curr_area, Math.max(left_area,right_area));
    }
}
