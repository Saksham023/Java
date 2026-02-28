package abcd;

import java.util.Arrays;
import java.util.Comparator;

public class Queue_Reconstruction_by_Height {
    public static void main(String[] args) {
        int [][] people = {{7,0},{4,4},{7,1},{5,0},{6,1},{5,2}};
//        for(int i=0; i<people.length; i++){
//                System.out.println(people[i][0] + "|" + people[i][1]);
//        }
//        System.out.println("****************");

        people = reconstructQueue(people);

//        for(int i=0; i<people.length; i++){
//            System.out.println(people[i][0] + "|" + people[i][1]);
//        }

    }

    public static int[][] reconstructQueue(int[][] people) {
        Arrays.sort(people, new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                if(o1[0] >= o2[0]){
                    return 1;
                }
                else{
                    return -1;
                }
            }
        });

        int [][] ans = new int[people.length][2];
        for (int[] an : ans) {
            Arrays.fill(an, -1);
        }
        for(int i=0; i< people.length; i++){
            int count = people[i][1];
            for(int j=0; j<people.length; j++){
                if(ans[j][0] == -1 && count==0){
                    ans[j][0] = people[i][0];
                    ans[j][1] = people[i][1];
                    break;
                }

                else if(ans[j][0] == -1 || ans[j][0] >= people[i][0]){
                    count--;
                }
            }
        }

//        for(int i=0; i<people.length; i++){
//            System.out.println(ans[i][0] + "|" + ans[i][1]);
//        }

        return ans;
    }
}
