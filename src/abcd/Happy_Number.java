package abcd;

public class Happy_Number {
    public static void main(String[] args) {

    }

    public boolean isHappy(int n) {
        int slow = n;
        int fast = next(n);

        while (fast!=1 && slow!=fast){
            slow = next(slow);
            fast = next(next(fast));
        }

        return fast==1;
    }

    public int next(int n){
        int ans = 0;
        while (n>0){
            int last = n%10;
            ans += (last*last);
            n /= 10;
        }

        return ans;
    }
}
