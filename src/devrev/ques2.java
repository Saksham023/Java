package devrev;

import java.util.Collections;
import java.util.PriorityQueue;

public class ques2 {
    public static void main(String[] args) {
        int [] arr = {6,18,8,14,10,12,18,9};
        System.out.println(func(arr,8,3));
    }

    public static int func(int [] score, int team, int m){
        PriorityQueue<Integer> pq1 = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> pq2 = new PriorityQueue<>(Collections.reverseOrder());

        int itr1 = 0;
        int itr2 = score.length-1;

        int ans = 0;

        for(int i=0; i<m; i++){
            if(itr1>itr2){
                break;
            }
            if(itr1==itr2){
                pq1.add(score[itr1]);
                itr1++;
                break;
            }
            if(itr1<score.length){
                pq1.add(score[itr1]);
                itr1++;
            }
            if(itr2>=0){
                pq2.add(score[itr2]);
                itr2--;
            }
        }


        for(int i=0; i<team; i++){
//            System.out.println(ans);
//            System.out.println(pq1);
//            System.out.println(pq2);
            int n1 = Integer.MIN_VALUE;
            int n2 = Integer.MIN_VALUE;

            if(!pq1.isEmpty()){
                n1 = pq1.remove();
            }
            if(!pq2.isEmpty()){
                n2 = pq2.remove();
            }

            if(n1>=n2){
                ans += n1;
                pq2.add(n2);
                if(itr1 <= itr2){
                    pq1.add(score[itr1]);
                    itr1++;
                }
            }
            else{
                ans += n2;
                pq1.add(n1);
                if(itr2 >= itr1){
                    pq2.add(score[itr2]);
                    itr2--;
                }
            }
        }

        return ans;
    }
}
