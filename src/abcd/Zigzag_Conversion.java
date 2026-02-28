package abcd;

public class Zigzag_Conversion {
    public static void main(String[] args) {

    }

    public String convert(String s, int numRows) {
        if(numRows == 1){
            return s;
        }
        StringBuilder ans = new StringBuilder();
        for(int i=1; i<=numRows; i++){
            if(i==1 || i==numRows){
                int temp = 2*(numRows-1);
                int idx = i-1;
                while(idx<s.length()){
                    ans.append(s.charAt(idx));
                    idx+=temp;
                }
            }
            else{
                int temp1 = 2*(numRows - i);
                int temp2 = 2*(i-1);

                int idx = i-1;
                boolean is_odd = true;

                while(idx < s.length()){
                    ans.append(s.charAt(idx));
                    if(is_odd){
                        idx += temp1;
                        is_odd = false;
                    }
                    else{
                        idx += temp2;
                        is_odd = true;
                    }
                }
            }
        }
        return ans.toString();
    }
}
