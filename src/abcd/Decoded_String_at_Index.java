package abcd;

public class Decoded_String_at_Index {
    public static void main(String[] args) {

    }

    public String decodeAtIndex(String s, int k) {
        long size = 0;

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);

            if(ch>='0' && ch<='9'){
                int times = ch - '0';
                size *= times;
            }
            else{
                size++;
            }
        }


        for(int i=(s.length()-1); i>=0; i--){
            char ch = s.charAt(i);
            k %= size;

            if(k==0 && (ch>='a' && ch<='z')){
                return ch+"";
            }

            if(ch>='0' && ch<='9'){
                int times = ch - '0';
                size /= times;
            }
            else{
                size--;
            }
        }

        return "";
    }











    // Memory Limit Exceeded :(
//    public String decodeAtIndex(String s, int k) {
//        StringBuilder ans = new StringBuilder();
//        for(int i=0; i<s.length(); i++){
//            char ch = s.charAt(i);
//            if(ch>='a' && ch<='z'){
//                ans.append(ch);
//            }
//            else{
//                int num = ch - '0';
//                String toAdd = ans.toString();
//                for(int x=1; x<num; x++){
//                    ans.append(toAdd);
//                }
//            }
//            if(ans.length() >= k){
//                System.out.println(ans);
//                return ""+ans.charAt(k-1);
//            }
//        }
//
//        return "";
//    }
}
