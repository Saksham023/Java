package abcd;

import java.util.Stack;

public class Score_of_Parentheses {
    public static void main(String[] args) {
//        func("(())");
    }


    public static int scoreOfParentheses(String s) {
        Stack<Character> stack = new Stack<>();
        int ans = 0;
        int open = 0;
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(ch == '('){
                if(s.charAt(i+1) == ')'){
                    stack.push(ch);
                    open++;
                }
                else{
                    int o = 1;
                    int c = 0;
                    int idx = (i+1);
                    while(idx<s.length() && o!=c){
                        if(s.charAt(idx) == '('){
                            o++;
                        }
                        else{
                            c++;
                        }
                        idx++;
                    }
                    int a = scoreOfParentheses(s.substring(i+1, idx-1));
                    ans += 2*a;
                    i = idx-1;
//                    System.out.println(i);
                }
            }
            else{
                stack.pop();
                open--;
                ans++;
            }
        }
        return ans;
    }





    // Wrong
//    public int scoreOfParentheses(String s) {
//        Stack<Character> stack = new Stack<>();
//        int ans = 0;
//        int open = 0;
//        int temp = 0;
//        for(int i=0; i<s.length(); i++){
//            char ch = s.charAt(i);
//            if(ch == '('){
//                stack.push(ch);
//                open++;
//            }
//            else{
//                if(open==1){
//                    stack.pop();
//                    open--;
//                    if(temp==0){
//                        ans++;
//                    }
//                    else{
//                        ans += 2*temp;
//                        temp=0;
//                    }
//                }
//                else{
//                    stack.pop();
//                    open--;
//                    temp++;
//                }
//            }
//        }
//        return ans;
//    }
}
