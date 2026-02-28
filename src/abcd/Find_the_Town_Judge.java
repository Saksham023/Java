package abcd;

import java.util.ArrayList;
import java.util.HashMap;

public class Find_the_Town_Judge {
    public static void main(String[] args) {

    }


    public int findJudge(int n, int[][] trust) {
        int [] arr = new int[n+1];
        for(int i=0; i<trust.length; i++){
            arr[trust[i][0]]--;
            arr[trust[i][1]]++;
        }

        for(int i=1; i<arr.length; i++){
            if(arr[i]==(n-1)){
                return i;
            }
        }

        return -1;
    }

    // Using graph
//    public int findJudge(int n, int[][] trust) {
//        HashMap<Integer, HashMap<Integer, Integer>> map = new HashMap<>();
//        for(int i=1; i<=n; i++){
//            map.put(i, new HashMap<>());
//        }
//
//        for(int i=0; i<trust.length; i++){
//            HashMap<Integer, Integer> temp = map.get(trust[i][0]);
//            temp.put(trust[i][1], 1);
//        }
//
//        ArrayList<Integer> list = new ArrayList<>();
//        for(int i : map.keySet()){
//            HashMap<Integer, Integer> temp = map.get(i);
//            if(temp.size()==0){
//                list.add(i);
//            }
//        }
//
//        if(list.size()==0){
//            return -1;
//        }
//
//        for(int i : list){
//            boolean ret_true = true;
//            for(int vtx : map.keySet()){
//                if(vtx==i){
//                    continue;
//                }
//                HashMap<Integer, Integer> temp = map.get(vtx);
//                if(!temp.containsKey(i)){
//                    ret_true = false;
//                    break;
//                }
//            }
//            if(ret_true){
//                return i;
//            }
//        }
//
//        return -1;
//
//    }
}
