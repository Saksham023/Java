package abcd;

import java.util.HashSet;

public class Jewels_and_Stones {
    public static void main(String[] args) {

    }

    public int numJewelsInStones(String jewels, String stones) {
        int ans = 0;
        for(int i=0; i<stones.length(); i++){
            for(int j=0; j<jewels.length(); j++){
                if(stones.charAt(i) == jewels.charAt(j)){
                    ans++;
                    break;
                }
            }
        }
        return ans;
    }





//    public int numJewelsInStones(String jewels, String stones) {
//        HashSet<Character> set = new HashSet<>();
//        for(int i=0; i<jewels.length(); i++){
//            set.add(jewels.charAt(i));
//        }
//
//        int ans = 0;
//
//        for(int i=0; i<stones.length(); i++){
//            if(set.contains(stones.charAt(i))){
//                ans++;
//            }
//        }
//
//        return ans;
//    }
}
