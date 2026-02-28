package abcd;

import java.util.HashMap;

public class _2327 {
    public static void main(String[] args) {

    }










    class Solution {
        public int peopleAwareOfSecret(int n, int delay, int forget) {
            HashMap<Long, Long> forg = new HashMap<>();
            HashMap<Long, Long> inc_inc = new HashMap<>();
            int mod = 1000000007;

            long inc = 0;
            long people = 1;
            forg.put((long) (forget+1), 1L);
            inc_inc.put((long) (delay+1), 1L);

            for(long i=2; i<=n; i++){
                if(inc_inc.containsKey(i)){
                    inc = (inc + inc_inc.get(i) + mod)%mod;
                }
                if(forg.containsKey(i)){
                    inc = (inc - forg.get(i) + mod)%mod;
                    people = (people - forg.get(i) + mod)%mod;
                }

                if(inc>0){
                    long fo = i+forget;
                    long de = i+delay;
                    inc_inc.put(de, (inc_inc.getOrDefault(de, 0L)+inc));
                    forg.put(fo, (forg.getOrDefault(fo, 0L)+inc));
                    people = (people+inc+mod)%mod;
                }
            }

            System.out.println(people);

            return (int)(people%mod);
        }
    }
}
