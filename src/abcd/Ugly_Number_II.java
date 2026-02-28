package abcd;

public class Ugly_Number_II {
    public static void main(String[] args) {

    }

    public int nthUglyNumber(int n) {
        int [] dp = new int[n+1];
        dp[1] = 1;

        int a = 1;
        int b = 1;
        int c = 1;

        for(int i=2; i<=n; i++){
            int fir = dp[a]*2;
            int sec = dp[b]*3;
            int third = dp[c]*5;

            int min = Math.min(fir, Math.min(sec, third));
            dp[i] = min;

            if(min == fir){
                a++;
            }
            if(min == sec){
                b++;
            }
            if(min == third){
                c++;
            }

        }

        for(int i=0; i<=n; i++){
            System.out.print(dp[i]+"  ");
        }

        return dp[n];
    }



//    public int nthUglyNumber(int n) {
//        int i = 1;
//        int count = 0;
//        while (true){
//            if(isUgly(i)){
//                count++;
//            }
//            if(count==n){
//                return n;
//            }
//            i++;
//        }
//
//    }
//
//    public boolean isUgly(int n) {
//
//        if(n<=0){
//            return false;
//        }
//        if(n==1){
//            return true;
//        }
//        while (n%2==0){
//            n/=2;
//        }
//        System.out.println(n);
//
//        for(int i=3; i<=Math.sqrt(n); i+=2){
//            while (n%i == 0){
//                if(i!=3 && i!=5){
//                    return false;
//                }
//                n/=i;
//            }
//        }
//
//        if(n>5){
//            return false;
//        }
//
//        return true;
//    }
}
