package abcd;

public class Basic_Calculator {
    public static void main(String[] args) {

    }

    class Solution {
        public int calculate(String s) {
            for(int i=0; i<s.length(); i++){
                char ch = s.charAt(i);
                if(ch==' '){
                    s = s.substring(0, i) + s.substring(i+1);
                }
            }
            return func(s);
        }

        public int func(String s){
//            System.out.println(s);
            char sign = 'p';
            int ans = 0;
            int i = 0;
            while(i<s.length()){
                char ch1 = s.charAt(i);
                if(ch1=='-'){
                    sign = 'n';
                    i++;
                }
                if(ch1=='+'){
                    sign = 'p';
                    i++;
                }

                if(ch1>='0' && ch1<='9'){
                    int start_idx = i;
                    i++;
                    while (i<s.length() && s.charAt(i)>='0' && s.charAt(i)<='9'){
                        i++;
                    }
                    int num = Integer.parseInt(s.substring(start_idx, i));
                    // System.out.println(num);
                    if(sign == 'p'){
                        ans += num;
                    }
                    else{
                        ans -= num;
                    }
                }

                if(ch1=='('){
//                    System.out.println(ans);
                    int start_idx = i;
                    i++;
                    int open = 1;
                    int close = 0;
                    while (open != close){
//                        System.out.println('*');
                        if(s.charAt(i) == '('){
                            open++;
                        }
                        if(s.charAt(i) == ')'){
                            close++;
                        }
                        i++;
                    }
//                    System.out.println(s.substring(start_idx+1, i-1));
                    int num = func(s.substring(start_idx+1, i-1));
                    // System.out.println(num);
                    if(sign == 'p'){
                        ans += num;
                    }
                    else{
                        ans -= num;
                    }
                }
            }

            return ans;
        }
    }
}
