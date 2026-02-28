package abcd;

public class Koko_Eating_Bananas {
    public static void main(String[] args) {

    }

    public int minEatingSpeed(int[] piles, int h) {
        int max = 0;
        for (int pile : piles) {
            if (pile > max) {
                max = pile;
            }
        }

        if(h == piles.length){
            return max;
        }

        int lo = 1;
        int hi = max;
        int ans = 0;
        while(lo<=hi){
            int mid = (lo+hi)/2;

            if(isPossible(piles, mid, h)){
                ans = mid;
                hi = mid-1;
            }
            else{
                lo = mid+1;
            }
        }
        return ans;
    }

    private boolean isPossible(int[] piles, int speed, int h) {
        int count = 0;
//        for (int pile : piles) {
//            count += Math.ceil((double) pile / speed);
//        }
        for (int pile : piles) {
            if(pile%speed == 0){
                count += (pile/speed);
            }
            else{
                int temp = 1 + (pile/speed);
                count += temp;
            }
        }
        return count <= h;
    }
}
