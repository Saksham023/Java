package abcd;

public class String_Compression {
    class Solution {
        public int compress(char[] chars) {
            char curr = '*';
            int count = 0;
            String ans = "";
            for(int i=0; i<chars.length; i++){
                if(chars[i] != curr){
                    if(i!=0){
                        ans += curr;
                        if(count>1){
                            ans+= count;
                        }
                    }
                    curr = chars[i];
                    count = 1;
                }
                else{
                    count++;
                }
            }
            ans+=curr;
            if(count>1){
                ans+= count;
            }
            for(int i=0; i< ans.length(); i++){
                chars[i] = ans.charAt(i);
            }
            return ans.length();
        }
    }
}