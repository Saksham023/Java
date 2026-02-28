package abcd;

public class Teemo_Attacking {
    public static void main(String[] args) {

    }

    public int findPoisonedDuration(int[] timeSeries, int duration) {
        int ans = 0;
        for(int i=0; i< timeSeries.length - 1; i++){
            if(timeSeries[i] + duration <= timeSeries[i+1]){
                ans += duration;
            }
            else{
                ans += (timeSeries[i+1] - timeSeries[i]);
            }
        }
        return ans + duration;
    }
}