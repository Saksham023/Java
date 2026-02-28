package CodeforcesContest8Mar;

import java.util.Scanner;
import java.util.Stack;

public class Twist_the_Permutation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            int [] arr = new int[n];
            for(int i=0; i<n; i++){
                arr[i] = sc.nextInt();
            }

            Stack<Integer> stack = new Stack<>();
            int num = n;
            for(int i=0; i<n; i++){
                int id = index(arr, num);
                int temp = (id+1)%num;
                arr = rot(arr, 0, num-1, temp);
                stack.push(temp);
                num--;
            }
            if(isAns(arr)){
                while(!stack.isEmpty()){
                    System.out.print(stack.pop() + " ");
                }
                System.out.println();
            }
            else{
                System.out.println("-1");
            }
        }
    }

    public static boolean isAns(int [] arr){
        for(int i=0; i<arr.length; i++){
            if(arr[i] != i+1){
                return false;
            }
        }
        return true;
    }

    public static int index(int [] arr, int n){
        for(int i=0; i<arr.length; i++){
            if(arr[i] == n){
                return i;
            }
        }
        return -1;
    }

    public static int[] rot(int [] arr,int si, int ei, int n){
        if(n==0){
            return arr;
        }

        int [] ans = new int[arr.length];
        int size = ei-si+1;

        for(int i=si; i<=ei; i++){
            int idx = i + n;
            if(idx > ei){
                idx = idx%size;
            }
            ans[i] = arr[idx];
        }

        for(int i=(ei+1); i<arr.length; i++){
            ans[i] = arr[i];
        }

        return ans;
    }
}
