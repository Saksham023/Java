package abcd;

public class Student_Attendance_Record_I {
    public static void main(String[] args) {

    }

    public boolean checkRecord(String s) {
        int abs = 0;
        for(int i=0; i<s.length(); i++){
            if(abs == 2){
                return false;
            }
            if(s.charAt(i) == 'A'){
                abs++;
            }
            if(s.charAt(i) == 'L'){
                int temp = 1;
                int iter = i+1;
                while(iter < s.length() && s.charAt(iter) == 'L'){
                    temp++;
                    iter++;
                }
                if(temp >= 3){
                    return false;
                }
            }
        }
        if(abs == 2){
            return false;
        }
        return true;
    }
}
