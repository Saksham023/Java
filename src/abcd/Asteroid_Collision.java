package abcd;

import java.util.Stack;

public class Asteroid_Collision {
    public static void main(String[] args) {

    }

    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();

        for(int i=0; i<asteroids.length; i++){
            boolean add = true;
            while (!stack.isEmpty() && stack.peek()>0 && asteroids[i]<0){
                if(stack.peek() > (asteroids[i]*(-1))){
                    add = false;
                    break;
                }
                else if(stack.peek() < (asteroids[i]*(-1))){
                    stack.pop();
                }
                else{
                    stack.pop();
                    add = false;
                    break;
                }
            }

            if(add){
                stack.push(asteroids[i]);
            }
        }

        int [] ans = new int[stack.size()];
        int i = ans.length-1;
        while (i>=0){
            ans[i] = stack.pop();
            i--;
        }

        return ans;
    }



















//    public int[] asteroidCollision(int[] asteroids) {
//        Stack<Integer> stack = new Stack<>();
//
//        for(int i=0; i<asteroids.length; i++){
//            if(stack.isEmpty()){
//                stack.push(asteroids[i]);
//            }
//            else{
//                if(asteroids[i] > 0){
//                    if(stack.peek() > 0){
//                        stack.push(asteroids[i]);
//                    }
//                    else{
//                        if((stack.peek()*(-1)) > asteroids[i]){
//                            continue;
//                        }
//                        else if((stack.peek()*(-1)) == asteroids[i]){
//                            stack.pop();
//                        }
//                        else{
//                            while(!stack.isEmpty() && stack.peek() < 0){
//                                if((stack.peek()*(-1)) < asteroids[i]){
//                                    stack.pop();
//                                }
//                                else{
//                                    break;
//                                }
//                            }
//                            if(stack.isEmpty()){
//                                stack.push(asteroids[i]);
//                            }
//                        }
//                    }
//                }
//                else{
//                    if(stack.peek() < 0){
//                        stack.push(asteroids[i]);
//                    }
//                    else{
//                        if(stack.peek() > (asteroids[i]*(-1))){
//                            continue;
//                        }
//                        else if((stack.peek()*(-1)) == asteroids[i]){
//                            stack.pop();
//                        }
//                        else{
//                            while(!stack.isEmpty() && stack.peek() > 0){
//                                if(stack.peek() < (asteroids[i]*(-1))){
//                                    stack.pop();
//                                }
//                                else{
//                                    break;
//                                }
//                            }
//                            if(stack.isEmpty()){
//                                stack.push(asteroids[i]);
//                            }
//                        }
//                    }
//                }
//            }
//        }
//
//        int [] ans = new int[stack.size()];
//        for(int i=(ans.length-1); i>=0; i--){
//            ans[i] = stack.pop();
//        }
//
//        return ans;
//    }
}
