package abcd;

import java.util.ArrayList;
import java.util.Stack;

public class Online_Stock_Span {
    public static void main(String[] args) {

    }


    class StockSpanner {
        Stack<Integer> stack;
        ArrayList<Integer> list;

        public StockSpanner() {
            stack = new Stack<>();
            list = new ArrayList<>();
        }

        public int next(int price) {
            list.add(price);
            while (!stack.isEmpty() && list.get(stack.peek()) <= price){
                stack.pop();
            }
            if(stack.isEmpty()){
                stack.push(list.size()-1);
                return list.size();
            }
            else{
                int ans = list.size()-1-stack.peek();
                stack.push(list.size()-1);
                return ans;
            }
        }
    }
}
