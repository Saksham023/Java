package abcd;

public class Number_of_Ways_to_Split_a_String {
    public static void main(String[] args) {

    }

    class Solution {
        public int numWays(String s) {
            int count = 0;
            for(int i=0; i<s.length(); i++){
                if(s.charAt(i) == '1'){
                    count++;
                }
            }
            long mod = 1000000007;

            if(count%3!=0){
                return 0;
            }
            if(count==0){
                long n = s.length();
                return (int) ((((n-2)*(n-1))/2)%mod);
            }

            count /= 3;

            int first = 0;
            int sec = 0;
            int third = 0;
            int first_end=0;
            int sec_start=0;
            int sec_end=0;
            int third_start=0;
            char posi = 'f';
            for(int i=0; i<s.length(); i++){
                if(posi=='f'){
                    if(s.charAt(i) == '1'){
                        first++;
                    }
                    if(first == count){
                        first_end = i;
                        posi = 's';
                    }
                }
                else if(posi=='s'){
                    if(s.charAt(i) == '1'){
                        sec++;
                    }
                    if(sec == 1 && sec_start==0){
                        sec_start = i;
                    }
                    if(sec == count){
                        sec_end = i;
                        posi = 't';
                    }
                }
                else{
                    if(s.charAt(i) == '1'){
                        third++;
                    }
                    if(third == 1){
                        third_start = i;
                        break;
                    }
                }
            }
            System.out.println(first_end);
            System.out.println(sec_start);
            System.out.println(sec_end);
            System.out.println(third_start);

            long ans = 1;
            ans = (((ans)*(sec_start - first_end))%mod);
            ans = (((ans)*(third_start - sec_end))%mod);

            return (int)(ans);
        }
    }












//    class Solution {
//        public int numWays(String s) {
//            int count = 0;
//            for(int i=0; i<s.length(); i++){
//                if(s.charAt(i) == '1'){
//                    count++;
//                }
//            }
//
//            if(count%3!=0){
//                return 0;
//            }
//
//            count /= 3;
//
//            int first = 0;
//            int ans = 0;
//            long mod = 1000000007;
//
//            int cut1 = -1;
////            if(s.charAt(0)=='1'){
////                first=1;
////            }
//
//            while (first<=count && cut1<s.length()-3){
//                cut1++;
//                // System.out.println(cut1);
//                if(s.charAt(cut1) == '1'){
//                    first++;
//                }
//                if(first<count){
//                    continue;
//                }
//                if(first>count){
//                    break;
//                }
//
//                int cut2 = cut1;
//                int sec = 0;
////                if(s.charAt(cut2)=='1'){
////                    sec = 1;
////                }
//                while (sec<=count && cut2<s.length()-2){
//                    cut2++;
//                    // System.out.print(cut2+" ");
//                    if(s.charAt(cut2)=='1'){
//                        sec++;
//                    }
//                    if(sec<count){
//                        continue;
//                    }
//                    if(sec>count){
//                        break;
//                    }
//
//                    ans = (int) ((ans+1)%mod);
//                }
//                // System.out.println();
//
//            }
//
//            return ans;
//        }
//    }
}
