package abcd;

public class Pairs_of_Songs_With_Total_Durations_Divisible_by_60 {
    public static void main(String[] args) {

    }

    public int numPairsDivisibleBy60(int[] time) {
        int [] arr = new int[60];
        for (int k : time) {
            arr[k % 60]++;
        }

        long ans = 0;
        int i = 1;
        int j = arr.length-1;
        ans += ((long) (arr[0]) *(arr[0] - 1))/2;
        while(i<=j){
            if(i==j){
                ans += ((long) (arr[i]) *(arr[i] - 1))/2;
            }
            else{
                ans += ((long) arr[i] * arr[j]);
            }
            i++;
            j--;
        }

        return (int) ans;
    }
}
