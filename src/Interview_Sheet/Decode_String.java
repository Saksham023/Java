package Interview_Sheet;

public class Decode_String {
    public static void main(String[] args) {

    }

    int index = 0;
    public String decodeString(String s) {
        StringBuilder sb = new StringBuilder();
        int k = 0;
        while (index < s.length()) {
            char c = s.charAt(index++);
            if (Character.isDigit(c)) {
                k *= 10;
                k += c - '0';
            } else if (Character.isLetter(c)) {
                sb.append(c);
            } else if (c == '[') {
                String subString = decodeString(s);
                for (int i = 0; i < k; i++) {
                    sb.append(subString);
                }
                k = 0;
            } else if (c == ']') {
                return sb.toString();
            }
        }
        return sb.toString();
    }

//    public String decodeString(String s) {
//        String helper = "";
//        while(!done(s)){
//            int idx = 0;
//            while(idx < s.length()){
//                if(s.charAt(idx)>='a' && s.charAt(idx)<='z'){
//                    helper += s.charAt(idx);
//                }
//                else{
//                    int end = idx+1;
//                    while (s.charAt(end)>='0' && s.charAt(end)<='9'){
//                        end++;
//                    }
//                    int num = Integer.parseInt(s.substring(idx, end));
//
//                }
//            }
//        }
//    }
//
//    public boolean done(String s){
//        for(int i=0; i<s.length(); i++){
//            if(s.charAt(i) == '['){
//                return false;
//            }
//        }
//        return true;
//    }
}
