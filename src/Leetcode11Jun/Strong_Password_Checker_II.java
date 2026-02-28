package Leetcode11Jun;

public class Strong_Password_Checker_II {
    public void main(String[] args) {
        System.out.println(strongPasswordCheckerII("IloveLe3tcode"));
    }

    public boolean strongPasswordCheckerII(String password) {
        return len(password) && upper(password) && lower(password) && digit(password) && spe_char(password) && cont(password);
    }

    public boolean len(String str){
        return str.length()>=8;
    }

    public boolean upper(String str){
        for(int i=0; i<str.length(); i++){
            if(str.charAt(i)>='A' && str.charAt(i)<='Z'){
                return true;
            }
        }

        return false;
    }

    public boolean lower(String str){
        for(int i=0; i<str.length(); i++){
            if(str.charAt(i)>='a' && str.charAt(i)<='z'){
                return true;
            }
        }

        return false;
    }

    public boolean digit(String str){
        for(int i=0; i<str.length(); i++){
            if(str.charAt(i)=='1' || str.charAt(i)=='2' || str.charAt(i)=='3' || str.charAt(i)=='4' || str.charAt(i)=='5' || str.charAt(i)=='6' || str.charAt(i)=='7' || str.charAt(i)=='8' || str.charAt(i)=='9' || str.charAt(i)=='0'){
                return true;
            }
        }

        return false;
    }

    public boolean spe_char(String str){
        for(int i=0; i<str.length(); i++){
            if(str.charAt(i)=='!' || str.charAt(i)=='@' || str.charAt(i)=='#' || str.charAt(i)=='$' || str.charAt(i)=='%' || str.charAt(i)=='^' || str.charAt(i)=='&' || str.charAt(i)=='*' || str.charAt(i)=='(' || str.charAt(i)==')' || str.charAt(i)=='-' || str.charAt(i)=='+'){
                return true;
            }
        }

        return false;
    }

    public boolean cont(String str) {
        char temp = str.charAt(0);
        for (int i = 1; i < str.length(); i++) {
            if(str.charAt(i) == temp){
                return false;
            }
            temp = str.charAt(i);
        }
        return true;
    }


}
