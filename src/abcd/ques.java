package abcd;

import java.util.*;

public class ques {
    public static void main(String[] args) {
        List<Integer> arr = new ArrayList<>();
        arr.add(3);
        arr.add(8);
        arr.add(-10);
        arr.add(23);
        arr.add(19);
        arr.add(-4);
        arr.add(-14);
        arr.add(27);
        minimumAbsDifference(arr);
//        arr.add(11);
        Collections.sort(arr);
        long min_diff = Long.MAX_VALUE;
        List<List<Integer>> ans = new ArrayList<>();
        for(int i=0; i<arr.size()-1; i++){
            long temp = arr.get(i+1) - arr.get(i);
            if(temp < min_diff){
                List<Integer> list = new ArrayList<>();
                list.add(arr.get(i));
                list.add(arr.get(i+1));
                min_diff = temp;
                ans.clear();
                ans.add(list);
            }
            else if(temp == min_diff){
                List<Integer> list = new ArrayList<>();
                list.add(arr.get(i));
                list.add(arr.get(i+1));
                ans.add(list);
            }
        }
//        for (List<Integer> an : ans) {
//            System.out.println(an.get(0) + " " + an.get(1));
//        }
    }


    public static void minimumAbsDifference(List<Integer> list) {
        int minElement = list.get(0);
        int maxElement = list.get(0);
        for (int num : list) {
            minElement = Math.min(minElement, num);
            maxElement = Math.max(maxElement, num);
        }
        int shift = -minElement;
        int[] line = new int[maxElement - minElement + 1];
        List<List<Integer>> answer = new ArrayList();
        for (int num : list) {
            line[num + shift] = 1;
        }
        int minPairDiff = maxElement - minElement;
        int prev = 0;
        for (int curr = 1; curr <= maxElement + shift; ++curr) {
            if (line[curr] == 0) {
                continue;
            }

            if (curr - prev == minPairDiff) {
                answer.add(Arrays.asList(prev - shift, curr - shift));
            } else if (curr - prev < minPairDiff) {
                answer = new ArrayList();
                minPairDiff = curr - prev;
                answer.add(Arrays.asList(prev - shift, curr - shift));
            }
            prev = curr;
        }
        for(List<Integer> li : answer){
            System.out.println(li.get(0) + " " + li.get(1));
        }
    }

//    public List<List<Integer>> minimumAbsDifference(int[] arr) {
//        Arrays.sort(arr);
//        int min_diff = Integer.MAX_VALUE;
//        List<List<Integer>> ans = new ArrayList<>();
//        for(int i=0; i<arr.length-1; i++){
//            int temp = arr[i+1] -arr[i];
//            if(temp < min_diff){
//                List<Integer> list = new ArrayList<>();
//                list.add(arr[i]);
//                list.add(arr[i+1]);
//                min_diff = temp;
//                ans.clear();
//                ans.add(list);
//            }
//            else if(temp == min_diff){
//                List<Integer> list = new ArrayList<>();
//                list.add(arr[i]);
//                list.add(arr[i+1]);
//                ans.add(list);
//            }
//        }
//        return ans;
//    }
}
