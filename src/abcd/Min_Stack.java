package abcd;

import java.util.Stack;

public class Min_Stack {
    public static void main(String[] args) {

    }



    class MinStack {

        private Stack<Long> stack;
        private long min;

        public MinStack() {
            stack = new Stack<>();
        }

        public void push(int val) {
            if(stack.isEmpty()){
                stack.push((long) val);
                min = val;
            }
            else{
                if(this.min > val){
                    long temp = 2L *val - this.min;
                    stack.push(temp);
                    this.min = val;
                }
                else{
                    stack.push((long) val);
                }
            }
        }

        public void pop() {
            if(stack.peek() >= min){
                stack.pop();
            }
            else{
                long code = stack.pop();
                this.min = 2* this.min - code;
            }
        }

        public int top() {
            if(stack.peek() >= min){
                return Math.toIntExact(stack.peek());
            }
            else{
                return (int) this.min;
            }
        }

        public int getMin() {
            return (int) this.min;
        }
    }
}
