package abcd;

public class Decode_String {
    public static void main(String[] args) {

    }

    public String decodeString(String s) {
        int i = 0;
        StringBuilder a = new StringBuilder();
        while(i < s.length()){
            char ch = s.charAt(i);
            int num = 0;
            if(ch >= 48 && ch<=57){
                int j = i;
                while(s.charAt(j) >= 48 && s.charAt(j) <= 57){
                    j++;
                }
                String temp = s.substring(i,j);
//                i = j;
                num = Integer.parseInt(temp);
                int open = 1, close = 0;
                int iter = j+1;
                while(open != close){
                    char chh = s.charAt(iter);
                    if(chh == '['){
                        open++;
                    }
                    else if(chh == ']'){
                        close++;
                    }
                    iter++;
                }
                String ans_1 = decodeString(s.substring(j, iter));
                System.out.println(ans_1);
                for(int x=0; x<num; x++){
                    a.append(ans_1);
                }
                i = iter;
            }
            else if(ch>=97 && ch<=122){
                a.append(ch);
                i++;
            }
            else if(ch == '['){
                return decodeString(s.substring(1,s.length()-1));
            }
        }
        return a.toString();
    }
}
