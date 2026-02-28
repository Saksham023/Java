package abcd;

public class Best_Time_to_Buy_and_Sell_Stock_II {
    public static void main(String[] args) {

    }

    public int maxProfit(int[] prices) {
        int ans = 0;
        int left_min = prices[0];

        for(int i=1; i< prices.length; i++){
            if(prices[i] > left_min){
                ans += (prices[i] - left_min);
            }
            left_min = prices[i];
        }

        return ans;
    }
}
