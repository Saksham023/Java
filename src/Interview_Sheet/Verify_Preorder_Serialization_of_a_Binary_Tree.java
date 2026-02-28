package Interview_Sheet;

import java.util.*;

public class Verify_Preorder_Serialization_of_a_Binary_Tree {
    public static void main(String[] args) {

    }

    public boolean isValidSerialization(String preorder) {
        if(preorder.equals("#")){
            return true;
        }
        int next = 0;
        int idx=0;
        Stack<String> s = new Stack<>();
        while(idx<preorder.length()) {
            while(next< preorder.length() && preorder.charAt(next)!=','){
                next++;
            }
            String curr = preorder.substring(idx, next);
            next++;
            idx = next;

            if(!curr.equals("#")){
                s.push(curr);
            }
            else{
                if(s.isEmpty()){
                    return false;
                }
                while(!s.isEmpty() && s.peek().equals("#")){
                    s.pop();
                    if(s.isEmpty()){
                        return false;
                    }
                    s.pop();
                }

                if(idx < preorder.length()){
                    s.push(curr);
                }
            }
        }
        return s.isEmpty();
    }
}
