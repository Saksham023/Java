package abcd;

public class Best_Time_to_Buy_and_Sell_Stock {
    public static void main(String[] args) {

    }

    public int maxProfit(int[] prices) {
        int ls = Integer.MAX_VALUE; // left smallest value
        int ans = 0;
        int temp =0 ;

        for(int i=0; i<prices.length; i++){
            ls = Math.min(ls, prices[i]);
            temp = prices[i] - ls;
            if(temp > ans){
                ans = temp;
            }
        }

        return ans;
    }


    // Slower Solution
//    public int maxProfit(int[] prices) {
//        int [] max = new int[prices.length];
//        max[max.length-1] = prices[prices.length-1];
//        for(int i=(prices.length-2); i>=0; i--){
//            max[i] = Math.max(max[i+1], prices[i]);
//        }
//        int ans = 0;
//        for(int i=0; i<prices.length; i++){
//            ans = Math.max(ans, (max[i] - prices[i]));
//        }
//        return ans;
//    }
}
