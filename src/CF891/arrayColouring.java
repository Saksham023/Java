package CF891;

import java.util.Arrays;
import java.util.Scanner;

public class arrayColouring {
    public static void main(String[] args) {
//        System.out.println(func(new int[]{3,4,5,1,2,3,1}));
        double d = intersectionArea(0,0,3,0,0,4);
        System.out.println(Double.toString(d));
    }



    public static double intersectionArea(int centerx1, int centery1, int radius1, int centerx2, int centery2, int radius2) {
        double p = 3.14;
        double dist, al, be, temp1, temp2;
        double ans;
        
        dist = Math.sqrt((centerx2 - centerx1) * (centerx2 - centerx1) + (centery2 - centery1) * (centery2 - centery1));

        if (dist > radius1 + radius2) {
            ans = 0;
        }

        else if (dist <= (radius1 - radius2) && radius1 >= radius2) {
            ans = p * (double) radius2 * (double) radius2;
        }

        else if (dist <= (radius2 - radius1) && radius2 >= radius1) {
            ans = p * (double) radius1 * (double) radius1;
        }

        else {
            al = Math.acos((radius1 * radius1 + dist * dist - radius2 * radius2) / (2 * radius1 * dist)) * 2;
            be = Math.acos((radius2 * radius2 + dist * dist - radius1 * radius1) / (2 * radius2 * dist)) * 2;
            temp1 = 0.5 * be * radius2 * radius2 - 0.5 * radius2 * radius2 * Math.sin(be);
            temp2 = 0.5 * al * radius1 * radius1 - 0.5 * radius1 * radius1 * Math.sin(al);
            ans = temp1 + temp2;
        }

        return ans;
    }


//    public static long func(int [] arr){
//        int [] minArrLeft = new int[arr.length];
//        int [] minArrRight = new int[arr.length];
//
//        minArrLeft[1] = arr[0];
//        minArrRight[arr.length-2] = arr[arr.length-1];
//
//        for(int i=2; i<arr.length; i++){
//            minArrLeft[i] = Math.min(minArrLeft[i-1], arr[i-1]);
//        }
//
//        for(int i=arr.length-3; i>=0; i--){
//            minArrRight[i] = Math.min(minArrRight[i+1], arr[i+1]);
//        }
//
//        long ans = Long.MAX_VALUE;
//        for(int i=1; i<arr.length-1; i++){
//            if(minArrLeft[i] < arr[i] && minArrRight[i] < arr[i]){
//                long temp = (long)(arr[i] + minArrLeft[i] + minArrRight[i]);
//                ans = Math.min(ans, temp);
//            }
//        }
////
//        if(ans == Long.MAX_VALUE){
//            return -1;
//        }
//
//        return ans;
//    }
}
