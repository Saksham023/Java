package abcd;

public class Long_Pressed_Name {
    public static void main(String[] args) {

    }

    public boolean isLongPressedName(String name, String typed) {
        int i = 0, j=0;

        while(i<name.length() && j<typed.length()){
            if(name.charAt(i) != typed.charAt(j)){
                return false;
            }
            if((i<name.length()-1 && name.charAt(i) != name.charAt(i+1)) || (i==name.length()-1)){
                char ch = typed.charAt(j);
                while(j<typed.length() && typed.charAt(j) == ch){
                    j++;
                }
                i++;
            }
            else{
                i++;
                j++;
            }
        }
        if(i<name.length() || j<typed.length()){
            return false;
        }

        return true;
    }
}
