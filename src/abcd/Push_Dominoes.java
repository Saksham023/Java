package abcd;

public class Push_Dominoes {
    public static void main(String[] args) {

    }

    public String pushDominoes(String dominoes) {
        int [] right = new int[dominoes.length()];
        int [] left = new int[dominoes.length()];

        for(int i=0; i<dominoes.length()-1; i++){
            if(dominoes.charAt(i) == 'R'){
                int temp = i+1;
                while(temp<dominoes.length() && dominoes.charAt(temp)=='.'){
                    right[temp] = 1;
                    temp++;
                }
                i=temp;
            }
        }
        for(int i=dominoes.length()-1; i>=1; i--){
            if(dominoes.charAt(i) == 'L'){
                int temp = i-1;
                while(temp>=0 && dominoes.charAt(temp)=='.'){
                    left[temp] = 1;
                    temp--;
                }
                i=temp;
            }
        }
        StringBuilder ans = new StringBuilder();
        for(int i=0; i<dominoes.length(); i++){
            char ch = dominoes.charAt(i);
            if(ch == 'R' || ch == 'L'){
                ans.append(ch);
            }
            else{
                if(left[i]==0 && right[i]==0){
                    ans.append(".");
                }
                else if(left[i]==0){
                    ans.append("R");
                }
                else if(right[i]==0){
                    ans.append("L");
                }
                else{
                    ans.append(".");
                }
            }
        }
        return ans.toString();
    }
}
