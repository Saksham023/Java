package abcd;

public class Gas_Station {
    public static void main(String[] args) {

    }

    class Solution {
        public int canCompleteCircuit(int[] gas, int[] cost) {
            int ans = 0;
            int net = 0;
            int curr = 0;

            for(int i=0; i<gas.length; i++){
                net += (gas[i] - cost[i]);
                curr += (gas[i] - cost[i]);

                if(curr < 0){
                    ans = i+1;
                    curr = 0;
                }
            }

            if(net < 0){
                return -1;
            }
            return ans;
        }
    }









    public int canCompleteCircuit(int[] gas, int[] cost) {
        int net = 0;
        int curr = 0;
        int ans = 0;
        for(int i=0; i<gas.length; i++){
            net += (gas[i] - cost[i]);

            curr += (gas[i] - cost[i]);

            if(curr < 0){
                ans = i+1;
                curr = 0;
            }
        }

        if(net < 0){
            return -1;
        }
        return ans;
    }
}
