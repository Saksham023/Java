package abcd;

public class Valid_Palindrome {
    public static void main(String[] args) {

    }

    public boolean isPalindrome(String s) {
        StringBuilder ans = new StringBuilder();
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) >= 65 && s.charAt(i) <= 90){
                char temp = (char)(s.charAt(i) + 32);
                ans.append(temp);
            }
            else if((s.charAt(i) >=48 && s.charAt(i)<= 57) || (s.charAt(i)>=97 && s.charAt(i)<=122)){
                ans.append(s.charAt(i));
            }
        }
        return func(ans.toString());
    }

    public boolean func(String str){
        for(int i=0; i<(str.length()); i++){
            if(str.charAt(i) != str.charAt(str.length()-1-i)){
                return false;
            }
        }
        return true;
    }
}
