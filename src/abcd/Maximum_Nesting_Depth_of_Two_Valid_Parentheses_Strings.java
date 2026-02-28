package abcd;

public class Maximum_Nesting_Depth_of_Two_Valid_Parentheses_Strings {
    public static void main(String[] args) {
        int [] ans = maxDepthAfterSplit("(()())");
        for(int i=0; i<ans.length; i++){
            System.out.println(ans[i]);
        }
    }

    public static int[] maxDepthAfterSplit(String seq) {
        int [] ans = new int [seq.length()];
        int a_depth = 0;
        int b_depth = 0;
        int a_open = 0;
        int b_open = 0;
        ans[0] = 0;
        for(int i=0; i<seq.length(); i++){
            if(seq.charAt(i) == '(' && seq.charAt(i+1) == ')'){
                if(b_depth == 0){
                    b_depth = 1;
                }
                else if(b_open > 0){
                    b_depth++;
                }
                ans[i] = 1;
                i++;
                ans[i] = 1;
                continue;
            }

            if(seq.charAt(i) == '('  &&  a_depth<=b_depth){
                if(a_depth==0){
                    a_depth=1;
                }
                else if(a_open > 0){
                    a_depth++;
                }
                a_open++;
                continue;
            }

            if(seq.charAt(i) == '('  &&  a_depth > b_depth){
                if(b_depth==0){
                    b_depth=1;
                }
                else if(b_open > 0){
                    b_depth++;
                }
                b_open++;
                ans[i] = 1;
                continue;
            }

            if(seq.charAt(i) == ')'){
                if(b_open > 0){
                    ans[i] = 1;
                    b_open--;
                }
                else{
                    a_open--;
                }
            }
        }
        return ans;
    }
}
