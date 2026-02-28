package abcd;

public class Guess_Number_Higher_or_Lower {
    public static void main(String[] args) {

    }

    int guess(int num){
        return 1;
    }

    public int guessNumber(int n) {
        int l = 1;
        int h = n;

        while(l<=h){
            int mid = l+(h-l)/2;

            if(guess(mid) == 0){
                return mid;
            }

            else if(guess(mid) == 1){
                l = mid+1;
            }

            else{
                h = mid-1;
            }
        }

        return l;
    }
}
