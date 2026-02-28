package abcd;

import java.util.Stack;

public class Baseball_Game {
    public static void main(String[] args) {

    }

    public int calPoints(String[] ops) {
        Stack<Integer> s = new Stack<>();
        for(int i=0; i< ops.length; i++){
            if(ops[i].equals("+")){
                int temp = s.pop();
                int t2 = s.peek();
                s.push(temp);
                s.push(temp+t2);
            }

            else if(ops[i].equals("C")){
                s.pop();
            }

            else if(ops[i].equals("D")){
                s.push((2*s.peek()));
            }

            else{
                s.push(Integer.valueOf(ops[i]));
            }
        }

        int ans = 0;
        while(!s.isEmpty()){
            ans += s.pop();
        }
        return ans;
    }
}
